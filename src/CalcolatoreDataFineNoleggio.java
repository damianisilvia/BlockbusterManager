import java.time.LocalDate;


    public class CalcolatoreDataFineNoleggio {

        public static LocalDate calcolaDataFine(LocalDate dataInizio, int giorni) {
            int giorno = dataInizio.getDayOfMonth();
            int mese = dataInizio.getMonthValue();
            int anno = dataInizio.getYear();
            int giorniDaAggiungere = giorni;

            while (giorniDaAggiungere > 0) {
                int giorniNelMese = giorniNelMese(mese, anno);
                if (giorno + giorniDaAggiungere > giorniNelMese) {
                    giorniDaAggiungere -= (giorniNelMese - giorno + 1);
                    giorno = 1;
                    mese++;
                    if (mese > 12) {
                        mese = 1;
                        anno++;
                    }
                } else {
                    giorno += giorniDaAggiungere;
                    giorniDaAggiungere = 0;
                }
            }

            return LocalDate.of(anno, mese, giorno);


        }

        private static int giorniNelMese(int mese, int anno) {
            return switch (mese) {
                case 4, 6, 9, 11 -> 30; //Aprile, Giugno, Settembre, Novembre
                case 2 -> (isBisestile(anno) ? 29 : 30); //Febbraio, controlla bisetile
                default -> 31;
            };
        }
        private static boolean isBisestile(int anno){ return (anno % 4 == 0 && anno % 100 != 0) || (anno % 400 == 0 );}
    }
