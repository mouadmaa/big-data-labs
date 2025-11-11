package edu.supmti.hadoop;

import java.io.IOException;

import org.apache.hadoop.conf.*;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
  public static void main(String[] args) throws IOException {
    Configuration conf = new Configuration();
    FileSystem fs = FileSystem.get(conf);

    Path filePath = new Path(args[0]);

    if (!fs.exists(filePath)) {
      FSDataOutputStream outStream = fs.create(filePath);

      outStream.writeUTF("Bonjour tout le monde !\n");
      outStream.writeUTF(args[1]);

      outStream.close();
    }

    fs.close();
  }
}
