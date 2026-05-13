package com.acme.files;

import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class CopyFileWithChannelAPI {

    public static void main(String[] args) throws Exception {

        ByteBuffer bb = ByteBuffer.allocate(1024);

        try(FileChannel sourceChannel = new FileInputStream("src/main/resources/files/source.txt").getChannel();
            FileChannel destinationChannel = FileChannel.open(Path.of("src/main/resources/files/destination.txt"),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {

            sourceChannel.read(bb);

            // If you do not flip the buffer, you will not get the content of the file.
            // However, the file will be created but empty or with null data.
            bb.flip();

            destinationChannel.write(bb);

        }

    }
}
