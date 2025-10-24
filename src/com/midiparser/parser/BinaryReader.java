package com.midiparser.parser;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

// Reads Binary from MIDI FIle
public class BinaryReader {
    private DataInputStream stream;

    public BinaryReader(String filepath) throws IOException{
        this.stream = new DataInputStream(new FileInputStream(filepath));
    }

    public int readByte() throws IOException{ // 1 byte
        return stream.readUnsignedByte();
    }

    public int readShort() throws IOException{ // 2 bytes
        return stream.readUnsignedShort();
    }

    public int readInt() throws IOException{ // 4 bytes
        return stream.readInt();
    }

    public byte[] readBytes(int n) throws IOException{ // n bytes
        byte[] bytes = new byte[n];
        stream.readFully(bytes);
        return bytes;
    }

    public String readString(int n) throws IOException{ // returns String
        return new String(readBytes(n));
    }

    public void close() throws IOException{
        stream.close();
    }

}
