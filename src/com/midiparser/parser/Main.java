package com.midiparser.parser;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            BinaryReader reader = new BinaryReader("IAm.mid");

            // Reads MIDI Header
            String magic = reader.readString(4);
            int headerSize = reader.readInt();
            int format = reader.readShort();
            int numTracks = reader.readShort();
            int ticksPerQuarter = reader.readShort();

            System.out.println("Magic: " + magic);
            System.out.println("Header Size: " + headerSize);
            System.out.println("Format: " + format);
            System.out.println("Tracks: " + numTracks);
            System.out.println("Ticks: " + ticksPerQuarter);

            reader.close();

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}