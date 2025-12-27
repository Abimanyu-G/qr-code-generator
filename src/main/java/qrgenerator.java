import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

class qrgenerator{
	public static void main(String args[]) throws WriterException, IOException{
		Scanner sc = new Scanner(System.in);
		System.out.println("Type the URL to convert: ");
		String url = sc.nextLine();
		System.out.println("Enter the file name: ");
		String file = sc.nextLine();
		
		Path path = new File ("D:\\qr\\saved\\"+file+ ".jpeg").toPath();
		
		BitMatrix matrix = new MultiFormatWriter().encode(url, BarcodeFormat.QR_CODE, 200, 200);
		
		MatrixToImageWriter.writeToPath(matrix, "jpg", path);
		
		System.out.println("QR generated successfully");
	}
}