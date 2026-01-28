import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ReadCSV {

    public ArrayList<CountryProfile> countries;
    public HashMap<String, CountryProfile> countrymap;
    String filename; 

    ReadCSV(String filename) {
        this.filename = filename;
        countries = new ArrayList<>();
        countrymap = new HashMap<>();
        readCSVGetList();
    }

    public HashMap<String, CountryProfile> getCountryMap() {
        return countrymap;
    }
   
    public ArrayList<CountryProfile> readCSVGetList() {
        // read csv
        // for each line, create a new ZipcodeInfo object
        // add to array list and also add to hashmap
        Scanner scanner;
        try {
            scanner = new Scanner(new File(filename));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.trim().isEmpty()) {
                    continue; 
                }
                String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                CountryProfile countryprofile = new CountryProfile();
                if (values.length == 0) continue;
                if (values[0].equals("Series Code")) {
                    continue; // first line
                }
                
                countryprofile.CountryName = values[1]; // 1st column
                countryprofile.CountryCode = values[2]; // 1st column
                for (int i = 3; i <= 22; i++) {
                    if (i >= values.length) {
                        countryprofile.literacyratesoveryears.add(-1.0);
                        continue;
                    }

                    String val = values[i].trim();

                    if (val.equals("..") || val.isEmpty()) {
                        countryprofile.literacyratesoveryears.add(-1.0);
                    } else {
                        if (val.matches("-?\\d+(\\.\\d+)?")) {
                            countryprofile.literacyratesoveryears.add(Double.parseDouble(val));
                        } else {
                            countryprofile.literacyratesoveryears.add(-1.0);
                        }
                    }
                }
                countries.add(countryprofile);
                countrymap.put(countryprofile.CountryName, countryprofile);
                addTechnologyInfo(countryprofile); //add info abt literacy rates
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return countries;
    }
    void addTechnologyInfo(CountryProfile countryprofile) {
        try {
            Scanner scanner = new Scanner(new File("InternetAccessDataperCountry.csv"));

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                // After splitting, clean up the quotes from the country name
                for (int i = 0; i < values.length; i++) {
                    values[i] = values[i].replace("\"", "").trim();
                }

                if (values.length < 3) {
                    continue;
                }

                if (values[0].equals("Series Name")) {
                    continue;
                }

                if (!values[1].equals(countryprofile.CountryName)) {
                    continue;
                }

                // Read the years
                for (int i = 4; i <= 15; i++) {
                    if (i >= values.length) break; 

                    String val = values[i].trim();
                    if (val.equals("..")) {
                        countryprofile.internetacessoveryears.add(-1.0);
                    } else {
                        countryprofile.internetacessoveryears.add(Double.parseDouble(val));
                    }
                }
                break; 
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
