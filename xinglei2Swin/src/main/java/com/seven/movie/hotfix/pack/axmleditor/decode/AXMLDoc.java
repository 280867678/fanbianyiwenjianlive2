package com.seven.movie.hotfix.pack.axmleditor.decode;

import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

public class AXMLDoc {
    private final String APPLICATION = "application";
    private final int CHUNK_RESOURCE_ID = 524672;
    private final int CHUNK_STRING_BLOCK = 1835009;
    private final int CHUNK_XML_TREE = 1048832;
    private final int MAGIC_NUMBER = 524291;
    private final String MANIFEST = XEditor.NODE_MANIFEST;
    private InputStream is;
    private int mDocSize;
    private ResBlock mResBlock;
    private StringBlock mStringBlock;
    private BXMLTree mXMLTree;

    public StringBlock getStringBlock() {
        return this.mStringBlock;
    }

    public ResBlock getResBlock() {
        return this.mResBlock;
    }

    public BXMLTree getBXMLTree() {
        return this.mXMLTree;
    }

    public BXMLNode getManifestNode() {
        for (BXMLNode bXMLNode : this.mXMLTree.getRoot().getChildren()) {
            if (XEditor.NODE_MANIFEST.equals(this.mStringBlock.getStringFor(((BTagNode) bXMLNode).getName()))) {
                return bXMLNode;
            }
        }
        return null;
    }

    public BXMLNode getApplicationNode() {
        BXMLNode manifestNode = getManifestNode();
        if (manifestNode == null) {
            return null;
        }
        for (BXMLNode bXMLNode : manifestNode.getChildren()) {
            if ("application".equals(this.mStringBlock.getStringFor(((BTagNode) bXMLNode).getName()))) {
                return bXMLNode;
            }
        }
        return null;
    }

    public void build(OutputStream outputStream) throws IOException {
        Throwable e;
        Throwable th;
        IntWriter intWriter;
        try {
            intWriter = new IntWriter(outputStream, false);
            try {
                this.mStringBlock.prepare();
                this.mResBlock.prepare();
                this.mXMLTree.prepare();
                this.mDocSize = ((this.mStringBlock.getSize() + 8) + this.mResBlock.getSize()) + this.mXMLTree.getSize();
                intWriter.writeInt(524291);
                intWriter.writeInt(this.mDocSize);
                this.mStringBlock.write(intWriter);
                this.mResBlock.write(intWriter);
                this.mXMLTree.write(intWriter);
                outputStream.flush();
                IOUtils.closeQuietly(new Closeable[]{intWriter, outputStream});
            } catch (IOException e2) {
                e = e2;
                try {
                    e.printStackTrace();
                    throw new IOException(e);
                } catch (Throwable th2) {
                    e = th2;
                    IOUtils.closeQuietly(new Closeable[]{intWriter, outputStream});
                    throw e;
                }
            }
        } catch (Throwable e3) {
            th = e3;
            intWriter = null;
            e = th;
            e.printStackTrace();
            throw new IOException(e);
        } catch (Throwable e32) {
            th = e32;
            intWriter = null;
            e = th;
            IOUtils.closeQuietly(new Closeable[]{intWriter, outputStream});
            throw e;
        }
    }

    public void testSize() throws IOException {
        PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        String str = "string block size:";
        stringBuilder.append(str);
        stringBuilder.append(this.mStringBlock.getSize());
        printStream.println(stringBuilder.toString());
        this.mStringBlock.prepare();
        printStream = System.out;
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(this.mStringBlock.getSize());
        printStream.println(stringBuilder.toString());
        printStream = System.out;
        stringBuilder = new StringBuilder();
        stringBuilder.append("res block size:");
        stringBuilder.append(this.mResBlock.getSize());
        printStream.println(stringBuilder.toString());
        this.mResBlock.prepare();
        printStream = System.out;
        stringBuilder = new StringBuilder();
        stringBuilder.append("res size:");
        stringBuilder.append(this.mResBlock.getSize());
        printStream.println(stringBuilder.toString());
        printStream = System.out;
        stringBuilder = new StringBuilder();
        str = "xml size:";
        stringBuilder.append(str);
        stringBuilder.append(this.mXMLTree.getSize());
        printStream.println(stringBuilder.toString());
        this.mXMLTree.prepare();
        printStream = System.out;
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(this.mXMLTree.getSize());
        printStream.println(stringBuilder.toString());
        printStream = System.out;
        stringBuilder = new StringBuilder();
        str = "doc size:";
        stringBuilder.append(str);
        stringBuilder.append(this.mDocSize);
        printStream.println(stringBuilder.toString());
        int size = ((this.mStringBlock.getSize() + 8) + this.mResBlock.getSize()) + this.mXMLTree.getSize();
        PrintStream printStream2 = System.out;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(size);
        printStream2.println(stringBuilder2.toString());
    }

    public void print() {
        PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("size:");
        stringBuilder.append(this.mDocSize);
        printStream.println(stringBuilder.toString());
        this.mXMLTree.print(new XMLVisitor(this.mStringBlock));
    }

    public void parse(InputStream inputStream) throws Exception {
        this.is = inputStream;
        IntReader intReader = new IntReader(inputStream, false);
        if (intReader.readInt() == 524291) {
            this.mDocSize = intReader.readInt();
            if (intReader.readInt() == 1835009) {
                parseStringBlock(intReader);
            }
            if (intReader.readInt() == 524672) {
                parseResourceBlock(intReader);
            }
            if (intReader.readInt() == 1048832) {
                parseXMLTree(intReader);
                return;
            }
            return;
        }
        throw new RuntimeException("Not valid AXML format");
    }

    public void release() {
        try {
            if (this.is != null) {
                this.is.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void parseStringBlock(IntReader intReader) throws Exception {
        StringBlock stringBlock = new StringBlock();
        stringBlock.read(intReader);
        this.mStringBlock = stringBlock;
    }

    private void parseResourceBlock(IntReader intReader) throws IOException {
        ResBlock resBlock = new ResBlock();
        resBlock.read(intReader);
        this.mResBlock = resBlock;
    }

    private void parseXMLTree(IntReader intReader) throws Exception {
        BXMLTree bXMLTree = new BXMLTree();
        bXMLTree.read(intReader);
        this.mXMLTree = bXMLTree;
    }
}
