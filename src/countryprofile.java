import java.util.ArrayList;
class CountryProfile {
    String CountryCode;
    String CountryName;

    ArrayList<Double> internetacessoveryears;
    ArrayList<Double> literacyratesoveryears;

    double educationSpending;
    double digitalDivideScore;

    int[] lityears = {1999,2000,2001,2002,2003,2004,2005,2006,2007,2008,2009,2010,2011,2012,2013,2014,2015,2016,2017,2018};
    int[] netyears = {1990,2000,2015,2016,2017,2018,2019,2020,2021,2022,2023,2024};

    CountryProfile() {
        literacyratesoveryears = new ArrayList<>();
        internetacessoveryears = new ArrayList<>();
    }
}