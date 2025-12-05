## Project 3 - Network systems and design
## Bowling game calc project
## Written by Trishelle Leal
## Dec 2025

## Imports
from socket import *
# import tinkter ??

# Setting up TCP client
clientSocket = socket(AF_INET, SOCK_STREAM) 
serverIP = input("Please enter the IP address of the server: ")
serverPort = 3333 
clientSocket.connect((serverIP, serverPort)) # handshake connection
print("Connection made")
flag = True

# Allows for multiple bowling games in one connection
while(flag):
    i = 0
    ## Asks for the input + creates repetitive output (All ten frames)
    while(i<10):
        frame = input(f"Please enter your score for frame {i+1}: ")
        if(frame.startswith("X") | (frame.isdigit() and len(frame)==2) | (len(frame) == 2 and frame[0].isdigit() and frame[1] == "/") | (len(frame) == 3 and frame[0].isdigit() and frame[1] == "/")): # Checks that it is valid input
            message = (str(i)+frame+"\n").encode()
            clientSocket.send(message)
            message = clientSocket.recv(2048).decode()
            print("Current score: "+ message)
            i+=1
            current = message
        else:
            print("Invalid input")

    ## Matches the final sending of the game statistics. 
    current = int(current)
    final = clientSocket.recv(2048).decode()
    if(current == 300):
        print("Wow! A perfect game! Amazing work")
    elif(current > 250):
        print("Great work today!")
    elif(current > 200):
        print("Good game today!")
    else:
        print("Keep working! Way to grind today!")

    # Shows the stats for the full game.
    print("Final game statistics: \n" + final)


    # Flag for good input
    bad = True

    # Menu to prompt the user to Quit or Continuelocal
    while (bad):
        again = input("Do you want to play again? Reply 'Y' for Yes, 'N' for No: ")
        if again not in ('Y', 'N'):
            print("Invalid Input")
        elif(again == 'N'):
            clientSocket.send(("GOODBYE"+"\n").encode())
            message = clientSocket.recv(2048).decode()
            print(message)
            print("Thank you for playing! You will be disconnected now.")
            bad = False
            flag = False
            clientSocket.close()
        else:
            bad = False
            clientSocket.send(("AGAIN"+"\n").encode())

