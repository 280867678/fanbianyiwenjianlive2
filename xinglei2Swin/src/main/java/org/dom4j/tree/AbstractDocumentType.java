package org.dom4j.tree;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.Visitor;
import org.dom4j.dtd.Decl;

public abstract class AbstractDocumentType extends AbstractNode implements DocumentType {
    public short getNodeType() {
        return (short) 10;
    }

    public String getPath(Element element) {
        return "";
    }

    public String getUniquePath(Element element) {
        return "";
    }

    public String getName() {
        return getElementName();
    }

    public void setName(String str) {
        setElementName(str);
    }

    public String getText() {
        List internalDeclarations = getInternalDeclarations();
        if (internalDeclarations == null || internalDeclarations.size() <= 0) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        Iterator it = internalDeclarations.iterator();
        if (it.hasNext()) {
            stringBuilder.append(((Decl) it.next()).toString());
            while (it.hasNext()) {
                Decl decl = (Decl) it.next();
                stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuilder.append(decl.toString());
            }
        }
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [DocumentType: ");
        stringBuilder.append(asXML());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public String asXML() {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder("<!DOCTYPE ");
        stringBuilder.append(getElementName());
        String publicID = getPublicID();
        String str = "\"";
        if (publicID == null || publicID.length() <= 0) {
            obj = null;
        } else {
            stringBuilder.append(" PUBLIC \"");
            stringBuilder.append(publicID);
            stringBuilder.append(str);
            obj = 1;
        }
        String systemID = getSystemID();
        if (systemID != null && systemID.length() > 0) {
            if (obj == null) {
                stringBuilder.append(" SYSTEM");
            }
            stringBuilder.append(" \"");
            stringBuilder.append(systemID);
            stringBuilder.append(str);
        }
        stringBuilder.append(">");
        return stringBuilder.toString();
    }

    public void write(Writer writer) throws IOException {
        Object obj;
        writer.write("<!DOCTYPE ");
        writer.write(getElementName());
        String publicID = getPublicID();
        String str = "\"";
        if (publicID == null || publicID.length() <= 0) {
            obj = null;
        } else {
            writer.write(" PUBLIC \"");
            writer.write(publicID);
            writer.write(str);
            obj = 1;
        }
        String systemID = getSystemID();
        if (systemID != null && systemID.length() > 0) {
            if (obj == null) {
                writer.write(" SYSTEM");
            }
            writer.write(" \"");
            writer.write(systemID);
            writer.write(str);
        }
        List<Decl> internalDeclarations = getInternalDeclarations();
        if (internalDeclarations != null && internalDeclarations.size() > 0) {
            writer.write(" [");
            for (Decl decl : internalDeclarations) {
                writer.write("\n  ");
                writer.write(decl.toString());
            }
            writer.write("\n]");
        }
        writer.write(">");
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
