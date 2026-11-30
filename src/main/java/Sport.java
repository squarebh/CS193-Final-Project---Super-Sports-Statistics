public enum Sport {

    // Created enum constants for each sport with their corresponding sport and league paths to prevent typos 
    NBA("basketball", "nba"),
    NFL("football", "nfl"),
    MLB("baseball", "mlb"),
    NHL("hockey", "nhl"),
    WNBA("basketball", "wnba");

    private final String sportPath;
    private final String leaguePath;

    Sport(String sportPath, String leaguePath) {
        this.sportPath = sportPath;
        this.leaguePath = leaguePath;
    }

    public String getSportPath() {
        return sportPath;
    }

    public String getLeaguePath() {
        return leaguePath;
    }
}