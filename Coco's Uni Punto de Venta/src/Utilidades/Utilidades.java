package Utilidades;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Utilidades {
    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");
    private static final DecimalFormat DF = new DecimalFormat("#,##0.00");

    public static String formatoFecha(Date fecha) {
        return SDF.format(fecha);
    }

    public static String formatoDinero(double monto) {
        return DF.format(monto);
    }

    public static Date parseFecha(String s) {
        try {
            return SDF.parse(s);
        } catch (Exception e) {
            System.out.println("Fecha inválida. Formato esperado: dd/MM/yyyy");
            return null;
        }
    }

    public static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número válido: ");
            }
        }
    }

    public static double leerDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número decimal válido: ");
            }
        }
    }
//Inicio de dia
    public static Date inicioDelDia(Date fecha) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }
//Fin de dia
    public static Date finDelDia(Date fecha) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTime();
    }
//Inicio de semana
    public static Date inicioDeSemana(Date fecha) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek()); // según locale
        return inicioDelDia(cal.getTime());
    }
//Fin de semana
    public static Date finDeSemana(Date fecha) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(inicioDeSemana(fecha));
        cal.add(Calendar.DAY_OF_YEAR, 6);
        return finDelDia(cal.getTime());
    }
//Inicio de mes
    public static Date inicioDeMes(int anio, int mesCeroBase) {
        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(Calendar.YEAR, anio);
        cal.set(Calendar.MONTH, mesCeroBase);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return inicioDelDia(cal.getTime());
    }
//Fin de mes
    public static Date finDeMes(int anio, int mesCeroBase) {
        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(Calendar.YEAR, anio);
        cal.set(Calendar.MONTH, mesCeroBase);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.add(Calendar.MONTH, 1);
        cal.add(Calendar.MILLISECOND, -1);
        return cal.getTime();
    }
//Inicio de año
    public static Date inicioDeAnio(int anio) {
        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(Calendar.YEAR, anio);
        cal.set(Calendar.DAY_OF_YEAR, 1);
        return inicioDelDia(cal.getTime());
    }
//Fin de año
    public static Date finDeAnio(int anio) {
        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(Calendar.YEAR, anio + 1);
        cal.set(Calendar.DAY_OF_YEAR, 1);
        cal.add(Calendar.MILLISECOND, -1);
        return cal.getTime();
    }
}