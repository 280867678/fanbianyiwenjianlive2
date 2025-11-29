package org.apache.commons.compress.archivers.sevenz;

class StreamMap {
    int[] fileFolderIndex;
    int[] folderFirstFileIndex;
    int[] folderFirstPackStreamIndex;
    long[] packStreamOffsets;

    StreamMap() {
    }
}
