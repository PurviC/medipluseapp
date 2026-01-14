package org.mediplusapp.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FutureDate {
	
	/*public static String getFutureDate(int daysInFuture, String dateFormat) {

		Calendar cal = Calendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		cal.add(Calendar.DATE, daysInFuture);
		String formattedDate = sdf.format(cal.getTime());
		System.out.println("Formatted Future Date: " + formattedDate);
		return formattedDate;

	}*/
	
	
		public static String getFutureDate(int daysInFuture, String dateFormat) {
		    return java.time.LocalDate.now()
		            .plusDays(daysInFuture)
		            .format(DateTimeFormatter.ofPattern(dateFormat));
		}
		
		public static void main(String[] args) {
		
		LocalDate futureDate = LocalDate.now().plusDays(10);

		String month = futureDate.format(DateTimeFormatter.ofPattern("MMMM"));
		String day   = futureDate.format(DateTimeFormatter.ofPattern("dd"));
		String year  = futureDate.format(DateTimeFormatter.ofPattern("yyyy"));

		System.out.println("month: " + month);
		System.out.println("day: " + day);
		System.out.println("year: " + year);


	}
}
