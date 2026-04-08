import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CopyFileText {
    public static void main(String[] args){
        CopyFileText copyFileText = new CopyFileText();
        List<String> copyFile = copyFileText.readFile("src/sourceFile.txt");
        if (!copyFile.isEmpty()){
            copyFileText.writeFile("result.txt", copyFile);
        } else {
            System.out.println("Không có dữ liệu để sao chép");
        }

    }

    public List<String> readFile(String filePath){
        List<String> lines = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()){
            System.out.println("Tệp nguồn không tồn tại!");
            return lines;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null){
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc tệp: " + e.getMessage());
        }
        return lines;
    }

    public void writeFile(String targetPath, List<String> sourcePath) {
        File targetFile = new File(targetPath);

        if (targetFile.exists()){
            System.err.println("Tệp đích đã tồn tại! Dữ liệu sẽ được ghi đè");
        }

        int totalCharacter = 0;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetFile))){
            for (int i=0; i < sourcePath.size(); i++){
                String line = sourcePath.get(i);
                bw.write(line);

                totalCharacter += line.length();

                if (i < sourcePath.size() - 1){
                    bw.newLine();
                    totalCharacter += 1;
                }
            }

            System.out.println("---- Sao chép thành công ----");
        } catch (IOException e){
            System.err.println("Lỗi ghi file: " + e.getMessage());
        }
    }
}
