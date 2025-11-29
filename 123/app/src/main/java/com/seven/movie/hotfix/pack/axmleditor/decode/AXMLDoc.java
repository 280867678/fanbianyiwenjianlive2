package com.seven.movie.hotfix.pack.axmleditor.decode;

import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

/* loaded from: classes12.dex */
public class AXMLDoc {
    private InputStream is;
    private int mDocSize;
    private ResBlock mResBlock;
    private StringBlock mStringBlock;
    private BXMLTree mXMLTree;
    private final int MAGIC_NUMBER = 524291;
    private final int CHUNK_STRING_BLOCK = 1835009;
    private final int CHUNK_RESOURCE_ID = 524672;
    private final int CHUNK_XML_TREE = 1048832;
    private final String MANIFEST = XEditor.NODE_MANIFEST;
    private final String APPLICATION = "application";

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
        IntWriter intWriter;
        Throwable th;
        IOException e;
        try {
            intWriter = new IntWriter(outputStream, false);
            try {
                try {
                    this.mStringBlock.prepare();
                    this.mResBlock.prepare();
                    this.mXMLTree.prepare();
                    this.mDocSize = this.mStringBlock.getSize() + 8 + this.mResBlock.getSize() + this.mXMLTree.getSize();
                    intWriter.writeInt(524291);
                    intWriter.writeInt(this.mDocSize);
                    this.mStringBlock.write(intWriter);
                    this.mResBlock.write(intWriter);
                    this.mXMLTree.write(intWriter);
                    outputStream.flush();
                    IOUtils.closeQuietly(intWriter, outputStream);
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    throw new IOException(e);
                }
            } catch (Throwable th2) {
                th = th2;
                IOUtils.closeQuietly(intWriter, outputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            intWriter = null;
        } catch (Throwable th3) {
            th = th3;
            intWriter = null;
            IOUtils.closeQuietly(intWriter, outputStream);
            throw th;
        }
    }

    public void testSize() throws IOException {
        PrintStream printStream = System.out;
        printStream.println("string block size:" + this.mStringBlock.getSize());
        this.mStringBlock.prepare();
        PrintStream printStream2 = System.out;
        printStream2.println("string block size:" + this.mStringBlock.getSize());
        PrintStream printStream3 = System.out;
        printStream3.println("res block size:" + this.mResBlock.getSize());
        this.mResBlock.prepare();
        PrintStream printStream4 = System.out;
        printStream4.println("res size:" + this.mResBlock.getSize());
        PrintStream printStream5 = System.out;
        printStream5.println("xml size:" + this.mXMLTree.getSize());
        this.mXMLTree.prepare();
        PrintStream printStream6 = System.out;
        printStream6.println("xml size:" + this.mXMLTree.getSize());
        PrintStream printStream7 = System.out;
        printStream7.println("doc size:" + this.mDocSize);
        int size = this.mStringBlock.getSize() + 8 + this.mResBlock.getSize() + this.mXMLTree.getSize();
        PrintStream printStream8 = System.out;
        printStream8.println("doc size:" + size);
    }

    public void print() {
        PrintStream printStream = System.out;
        printStream.println("size:" + this.mDocSize);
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
