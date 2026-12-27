package model;

public class Match {
    private Team localTeam;
    private Team visitorTeam;
    private int localGoals;
    private int visitorGoals;
    private String date;

    public Match(Team localTeam, Team visitorTeam, int localGoals, int visitorGoals, String date) {
        this.localTeam = localTeam;
        this.visitorTeam = visitorTeam;
        this.localGoals = localGoals;
        this.visitorGoals = visitorGoals;
        this.date = date;
    }

    public Match(Team local, Team visitor) {
        this(local, visitor, 0, 0, "TBD");
    }

    public Team getLocalTeam() {
        return localTeam;
    }

    public void setLocalTeam(Team localTeam) {
        this.localTeam = localTeam;
    }

    public Team getVisitorTeam() {
        return visitorTeam;
    }

    public void setVisitorTeam(Team visitorTeam) {
        this.visitorTeam = visitorTeam;
    }

    public int getLocalGoals() {
        return localGoals;
    }

    public void setLocalGoals(int localGoals) {
        this.localGoals = localGoals;
    }

    public int getVisitorGoals() {
        return visitorGoals;
    }

    public void setVisitorGoals(int visitorGoals) {
        this.visitorGoals = visitorGoals;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }


    /**
     * Updates the statistics for the teams based on the goals scored in the match.
     *
     * Precondition: The goals for both local and visitor teams must be set. The teams must be valid.
     * Postcondition: The points for the teams are updated based on the match result:
     * - 3 points to the winning team.
     * - 1 point to each team if the match is a draw.
     *
     * @throws NullPointerException If either localTeam or visitorTeam is not initialized.
     */
    public void updateTeamStats() {
        localTeam.setPoints(localTeam.getPoints() + localPoints());
        visitorTeam.setPoints(visitorTeam.getPoints() + visitorPoints());
    }

    /**
     * Removes the points this match awarded, so the match can be undone even after
     * later matches changed the same teams' points.
     *
     * Precondition: updateTeamStats was called for this match.
     * Postcondition: Both teams lose exactly the points this match gave them.
     */
    public void revertTeamStats() {
        localTeam.setPoints(localTeam.getPoints() - localPoints());
        visitorTeam.setPoints(visitorTeam.getPoints() - visitorPoints());
    }

    /**
     * @return Points the local team earns from this result: 3 for a win, 1 for a draw, 0 for a loss.
     */
    public int localPoints() {
        return localGoals > visitorGoals ? 3 : localGoals == visitorGoals ? 1 : 0;
    }

    /**
     * @return Points the visitor team earns from this result: 3 for a win, 1 for a draw, 0 for a loss.
     */
    public int visitorPoints() {
        return visitorGoals > localGoals ? 3 : localGoals == visitorGoals ? 1 : 0;
    }


    /**
     * Returns a string representing the key information for the match (team names).
     *
     * Precondition: The localTeam and visitorTeam must be initialized.
     * Postcondition: No change to the system.
     *
     * @return A string in the format "TeamA vs TeamB".
     */
    public String getKeyInfo() {
        return localTeam.getName() + " vs " + visitorTeam.getName();
    }


    /**
     * Returns a string representation of the match with goals and date.
     * If the match is yet to be played, the string indicates "To be played".
     *
     * Precondition: The localTeam, visitorTeam, and date must be initialized.
     * Postcondition: No change to the system.
     *
     * @return A string representing the match details, including the score and date.
     */
    @Override
    public String toString() {
        if ("TBD".equals(date)) {
            return localTeam.getName() + " vs " + visitorTeam.getName() + " (To be played)";
        }
        return localTeam.getName() + " " + localGoals + " - " + visitorGoals + " " + visitorTeam.getName() + " (" + date + ")";
    }
}
