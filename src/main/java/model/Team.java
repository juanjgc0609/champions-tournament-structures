package model;

/**
 * Class representing a team in the Champions League.
 */
public class Team implements Comparable<Team> {
    private String name;
    private String country;
    private int numberOfTitles;
    private double coefficientUEFA;
    private int points;
    private int previousPoints;

    /**
     * Constructor to create a new team.
     *
     * @param name Name of the team
     * @param country Country of the team
     * @param numberOfTitles Number of titles won by the team
     * @param coefficientUEFA UEFA coefficient of the team
     */
    public Team(String name, String country, int numberOfTitles, double coefficientUEFA) {
        this.name = name;
        this.country = country;
        this.numberOfTitles = numberOfTitles;
        this.coefficientUEFA = coefficientUEFA;
        this.points = 0;
    }

    /**
     * Saves the current points of the team as the previous points.
     *
     * Precondition: The team must have a valid points value.
     * Postcondition: The current points are saved as previous points.
     */
    public void savePreviousPoints() {
        this.previousPoints = this.points;
    }

    /**
     * Restores the previous points of the team.
     *
     * Precondition: The previous points must have been saved using savePreviousPoints().
     * Postcondition: The team's points are restored to their previous value.
     */
    public void restorePreviousStats() {
        this.points = this.previousPoints;
    }
    /**
     * Gets the name of the team.
     *
     * @return Name of the team
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the team.
     *
     * @param name New name of the team
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the country of the team.
     *
     * @return Country of the team
     */
    public String getCountry() {
        return country;
    }

    /**
     * Sets the country of the team.
     *
     * @param country New country of the team
     */
    public void setCountry(String country) {
        this.country = country;
    }

    /**
     * Gets the number of titles won by the team.
     *
     * @return Number of titles
     */
    public int getNumberOfTitles() {
        return numberOfTitles;
    }

    /**
     * Sets the number of titles won by the team.
     *
     * @param numberOfTitles New number of titles
     */
    public void setNumberOfTitles(int numberOfTitles) {
        this.numberOfTitles = numberOfTitles;
    }

    /**
     * Gets the UEFA coefficient of the team.
     *
     * @return UEFA coefficient
     */
    public double getCoefficientUEFA() {
        return coefficientUEFA;
    }

    /**
     * Sets the UEFA coefficient of the team.
     *
     * @param coefficientUEFA New UEFA coefficient
     */
    public void setCoefficientUEFA(double coefficientUEFA) {
        this.coefficientUEFA = coefficientUEFA;
    }

    /**
     * Gets the points accumulated by the team.
     *
     * @return Points of the team
     */
    public int getPoints() {
        return points;
    }

    /**
     * Sets the points accumulated by the team.
     *
     * @param points New number of points
     */
    public void setPoints(int points) {
        this.points = points;
    }

    /**
     * Compares this team with another for sorting purposes.
     * First, it compares the points; if they are equal, it compares the UEFA coefficient.
     *
     * @param other The other team to compare with
     * @return A negative integer, zero, or a positive integer as this team is less than, equal to, or greater than the specified team
     */
    @Override
    public int compareTo(Team other) {
        if (this.points != other.points) {
            return Integer.compare(this.points, other.points);
        }
        return Double.compare(this.coefficientUEFA, other.coefficientUEFA);
    }

    /**
     * Checks if this team is equal to another object.
     *
     * @param obj The object to compare with
     * @return True if the teams are the same, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Team team = (Team) obj;
        return name.equals(team.name);
    }

    /**
     * Returns the hash code for this team.
     *
     * @return The hash code of the team
     */
    @Override
    public int hashCode() {
        return name.hashCode();
    }

    /**
     * Returns a string representation of the team.
     *
     * @return A string representing the team
     */
    @Override
    public String toString() {
        return name + " (" + country + ") - Points: " + points + ", UEFA Coefficient: " + coefficientUEFA;
    }
}
