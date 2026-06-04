import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;

public class ImageClassifier {
    
    public static String analyzeImage(BufferedImage img) {
        int width = img.getWidth();
        int height = img.getHeight();
        
        long redSum = 0, greenSum = 0, blueSum = 0;
        int sampleCount = 0;
        
        // Sample every 10th pixel for performance
        for (int y = 0; y < height; y += 10) {
            for (int x = 0; x < width; x += 10) {
                int rgb = img.getRGB(x, y);
                redSum += (rgb >> 16) & 0xFF;
                greenSum += (rgb >> 8) & 0xFF;
                blueSum += rgb & 0xFF;
                sampleCount++;
            }
        }
        
        if (sampleCount == 0) return "Could not analyze image";
        
        int avgRed = (int)(redSum / sampleCount);
        int avgGreen = (int)(greenSum / sampleCount);
        int avgBlue = (int)(blueSum / sampleCount);
        
        // Color-based classification
        if (avgRed > avgGreen && avgRed > avgBlue) {
            return "🔥 Warm/Red tones detected - Possible sunset, fire, or reddish objects";
        } else if (avgGreen > avgRed && avgGreen > avgBlue) {
            return "🌿 Green/Nature tones detected - Likely plants, grass, or outdoor scenes";
        } else if (avgBlue > avgRed && avgBlue > avgGreen) {
            return "💙 Blue/Cool tones detected - Probably sky, water, or cool-colored scenes";
        } else {
            return "⚖️ Balanced colors - Could be urban, grayscale, or mixed scenes";
        }
    }
    
    public static void main(String[] args) {
        System.out.println("📸 AI Image Classifier");
        System.out.println("----------------------");
        
        if (args.length < 1) {
            System.out.println("Usage: java ImageClassifier <image-path-or-url>");
            System.out.println("Example: java ImageClassifier photo.jpg");
            System.out.println("Example: java ImageClassifier https://example.com/image.jpg");
            return;
        }
        
        try {
            BufferedImage image;
            if (args[0].startsWith("http")) {
                System.out.println("Loading image from URL...");
                image = ImageIO.read(new URL(args[0]));
            } else {
                System.out.println("Loading image from file...");
                image = ImageIO.read(new File(args[0]));
            }
            
            if (image == null) {
                System.out.println("❌ Error: Could not load image. Check the file path or URL.");
                return;
            }
            
            System.out.println("✅ Image loaded successfully!");
            System.out.println("📏 Dimensions: " + image.getWidth() + " x " + image.getHeight());
            System.out.println("🔍 Analysis Result: " + analyzeImage(image));
            
        } catch (IOException e) {
            System.out.println("❌ Error loading image: " + e.getMessage());
            System.out.println("Tip: Make sure the file exists and is a valid image (JPG, PNG, etc.)");
        }
    }
}