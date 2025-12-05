package bowling;

public class Bowling {

	private String[] frames;
	private int strikes;
	private int spares;
	private int gamescore;
	private int[] framescores;

	// Constructor
	public Bowling() {
		this.frames = new String[10];
		this.framescores = new int[10];

	}
	
	/**
	 * Function used to calculate the bowling score frame by frame. 
	 * @param frame: String containing the frame contents (to be already validated)
	 * @param number: Frame number.
	 * @return current score. 
	 */
	public int frame(String frame, int number) {
		String firstShot = frame.substring(0,1);
		this.frames[number] = frame;
		if (isStrike(firstShot)) {
			strikes++;
			if (number > 1 && isStrike(frames[number-1]) && isStrike(frames[number-2])) {
				gamescore += 30;
			}
			else if  (number >  0 && (isStrike(frames[number-1]) || (frames[number-1].length() > 1 && isSpare(frames[number-1].substring(1,2))))){
				gamescore += 20;
			}
			else {
				gamescore += 10;
			}
		}
		else {
			int shot = Integer.parseInt(firstShot);
			String secondShot =  frames[number].substring(1,2);
			if(number > 1) {
				if(number > 1 && (isStrike(frames[number-1]) && isStrike(frames[number-2]))) {
					if(isSpare(secondShot)) {
						gamescore += shot*3 + (10-shot)*2;
						spares++;

					}
					else {
						int shot2 = Integer.parseInt(secondShot);
						gamescore += shot*2;
						gamescore += shot + (shot2*2);
					}
				}
				else if(frames[number-1].substring(0,1).equals("X")) {
					gamescore += 10;
					if(isSpare(secondShot)) {
						gamescore += (10);
						spares++;

					}
					else {
						int shot2 = Integer.parseInt(secondShot);
						gamescore += shot + (shot2);
					}
				}
				else if (frames[number-1].length() > 1 && isSpare(frames[number-1].substring(1,2))) {
					gamescore += shot;
					if(isSpare(secondShot)) {
						gamescore += 10;
						spares++;
					}
					else {
						int shot2 = Integer.parseInt(secondShot);
						gamescore += shot + shot2;
					}
				}
				else if(isSpare(secondShot)) {
					gamescore += 10;
					spares++;

				}
				else {
					int shot2 = Integer.parseInt(secondShot);
					gamescore += shot + shot2;
				}
			}
			else {
				if(isSpare(secondShot)) {
					gamescore += 10;
					spares++;

				}
				else {
					int shot2 = Integer.parseInt(secondShot);
					gamescore += shot + shot2;
				}
			}
		}
		if(number == 9 && frame.length() == 3) {
			String secondShot = frames[9].substring(1,2);
			String fill = frames[9].substring(2,3);
			if (isStrike(firstShot) && isStrike(frames[number-1])){
				if(isStrike(secondShot)){
					strikes++;
					gamescore += 20;
					if (isStrike(fill)) {
						strikes++;
						gamescore+=10;

					}
					else {
						gamescore+=Integer.parseInt(fill);
					}
				}
				else if (isSpare(fill)) {
					gamescore += Integer.parseInt(secondShot);
					gamescore+=10;
					spares++;

				}
				else {
					gamescore += Integer.parseInt(fill);
				}
			}

			else if(isStrike(secondShot)){
				gamescore += 10;
				if (isStrike(fill)) {
					gamescore+=10;
					strikes++;

				}
				else {
					gamescore+=Integer.parseInt(fill);
				}
			}
			else if (isSpare(secondShot)) {
				spares++;
				if((isStrike(fill))) {
					gamescore+= 10;
					strikes++;
				}
				else {
					int fillnum = Integer.parseInt(fill);
					gamescore += fillnum;
				}

			}
			else {
				if (isStrike(firstShot)) {
					if (isSpare(fill)) {
						gamescore+=10;
						spares++;
					}
					else {
						gamescore += Integer.parseInt(secondShot)+ Integer.parseInt(fill);
					}
				}
			}
			this.framescores[number] = gamescore;
		}

		return gamescore;

	}

	/**
	 * Presents the game statistics. 
	 */
	public String toString() {
		String stats = "";
		stats += "Score: " + gamescore + "\n";
		stats += "Spares: " + ((spares/10.0)*100) + "% \n";
		stats += "Strikes: " + ((strikes/10.0)*100) + "%  \n";

		return stats;

	}

	/**
	 * Function used to facilitate the distinction of the shot.
	 * @param frame: String or substring of the string input by the user. 
	 * @return: boolean depending on the contents of the string. 
	 */
	private boolean isStrike(String frame) {
		return frame.equals("X");
	}
	
	/**
	 * Function used to facilitate the distinction of the shot.
	 * @param frame: String or substring of the string input by the user. 
	 * @return: boolean depending on the contents of the string. 
	 */
	private boolean isSpare(String secondShot) {
		return secondShot.equals("/");
	}

}