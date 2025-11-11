package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
  public static void main(String[] args) {
    Configuration conf = new Configuration();

    try {
      FileSystem fs = FileSystem.get(conf);
      Path filePath = new Path("/user/root/input/purchases.txt");

      if (!fs.exists(filePath)) {
        System.out.println("File does not exist!");
        return;
      }

      FileStatus status = fs.getFileStatus(filePath);
      System.out.println("File Name: " + filePath.getName());
      System.out.println("File Size: " + status.getLen() + " bytes");
      System.out.println("File Owner: " + status.getOwner());
      System.out.println("File Permission: " + status.getPermission());
      System.out.println("File Replication: " + status.getReplication());
      System.out.println("File Block Size: " + status.getBlockSize());

      // Rename file
      Path newPath = new Path("/user/root/input/achats.txt");
      boolean renamed = fs.rename(filePath, newPath);
      System.out.println("File renamed: " + renamed);

      fs.close();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
