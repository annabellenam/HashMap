import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class App {
    static Scanner sc = new Scanner(System.in);

    static ReadCSV reader;
    static ArrayList<CountryProfile> countries;
    static HashMap<String, CountryProfile> countrymap;

    public static void main(String[] args) throws Exception {
        gameIntro();
    }
    public static void gameIntro() {
                reader = new ReadCSV("CountryLiteracyDataperCountry.csv");
                countries = reader.countries;
                countrymap = reader.getCountryMap();

                System.out.println("INTERNET ACCESS AND EDUCATION DATA: ");
                System.out.println("-------------------------------------------------------------------------------------");
                System.out.println("Type the number corresponding to what data you want to access");
                    System.out.println("[1]: Acess a Specific Country's Data");
                    System.out.println("[2]: Data Analysis of Correlation");
                if (!sc.hasNextInt()) { 
                        sc.next();
                        System.out.println( "\u001B[38;5;198m"+"Unidentifiable input. Please enter '1' to play"+"\u001B[0m");
                        
                        gameIntro();
                        return;
                }
                int play = sc.nextInt();
                if (play != 1 && play != 2) {
                        System.out.println("\u001B[38;5;198m"+"Unidentifiable input. Please enter '1' to play"+"\u001B[0m");
                        gameIntro();
                        return;
                }
                else {
                    if (play ==1) {
                        SpecificCountryDataStart();
                    } else if (play == 2) {
                        DataAnalysisofCorrelationStart();
                    } 
                    
                }

        }
    
    public static void DataAnalysisofCorrelationStart() {
        //digital divide scores, highest rates --> literacy, internet, education how do they all correlate 
    }

    public static void SpecificCountryDataStart() {
        System.out.println("Here is a list of all available countries:");
        for (int i = 0; i< countries.size(); i++ ) {
            System.out.println(countries.get(i).CountryName);
        }
        CountryProfile inputCountry = InputCountryMethod();
        System.out.println("-------------------------------------------------------------");
        System.out.println(inputCountry.CountryName + "/" + inputCountry.CountryCode); //do in bold
        System.out.println("LITERACY RATES OVER THE YEARS:");
        for (int i =0; i < inputCountry.literacyratesoveryears.size(); i++) {
            System.out.printf("%d: %.2f\n",
                inputCountry.lityears[i],
                inputCountry.literacyratesoveryears.get(i)
            );
        }
        System.out.println(" ");
        System.out.println("INTERNET ACCESS RATES OVER THE YEARS:");
        for (int i =0; i < inputCountry.internetacessoveryears.size(); i++) {
            System.out.printf("%d: %.2f \n", inputCountry.netyears[i], inputCountry.internetacessoveryears.get(i));
        }
    }
    public static CountryProfile InputCountryMethod() {
        System.out.println("Enter in a country to see data:");
        String inputcountry = sc.nextLine();

        if (reader.countrymap.containsKey(inputcountry)) {
            return reader.countrymap.get(inputcountry);
        } else {
            System.out.println("Please enter a country");
            return InputCountryMethod();
        }
    }

}
