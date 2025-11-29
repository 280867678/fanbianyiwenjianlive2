package org.dom4j.tree;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.StringTokenizer;
import org.dom4j.Element;
import org.dom4j.ProcessingInstruction;
import org.dom4j.Visitor;

public abstract class AbstractProcessingInstruction extends AbstractNode implements ProcessingInstruction {
    public short getNodeType() {
        return (short) 7;
    }

    public boolean removeValue(String str) {
        return false;
    }

    public String getPath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "processing-instruction()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getPath(element));
        stringBuilder.append("/processing-instruction()");
        return stringBuilder.toString();
    }

    public String getUniquePath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "processing-instruction()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getUniquePath(element));
        stringBuilder.append("/processing-instruction()");
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [ProcessingInstruction: &");
        stringBuilder.append(getName());
        stringBuilder.append(";]");
        return stringBuilder.toString();
    }

    public String asXML() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<?");
        stringBuilder.append(getName());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(getText());
        stringBuilder.append("?>");
        return stringBuilder.toString();
    }

    public void write(Writer writer) throws IOException {
        writer.write("<?");
        writer.write(getName());
        writer.write(ConstantUtils.PLACEHOLDER_STR_ONE);
        writer.write(getText());
        writer.write("?>");
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void setValue(String str, String str2) {
        throw new UnsupportedOperationException("This PI is read-only and cannot be modified");
    }

    public void setValues(Map<String, String> map) {
        throw new UnsupportedOperationException("This PI is read-only and cannot be modified");
    }

    public String getName() {
        return getTarget();
    }

    public void setName(String str) {
        setTarget(str);
    }

    protected String toString(Map<String, String> map) {
        StringBuilder stringBuilder = new StringBuilder();
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            stringBuilder.append(str);
            stringBuilder.append("=\"");
            stringBuilder.append(str2);
            stringBuilder.append("\" ");
        }
        stringBuilder.setLength(stringBuilder.length() - 1);
        return stringBuilder.toString();
    }

    protected Map<String, String> parseValues(String str) {
        Map<String, String> hashMap = new HashMap();
        StringTokenizer stringTokenizer = new StringTokenizer(str, " ='\"", true);
        while (stringTokenizer.hasMoreTokens() != null) {
            str = getName(stringTokenizer);
            if (stringTokenizer.hasMoreTokens()) {
                hashMap.put(str, getValue(stringTokenizer));
            }
        }
        return hashMap;
    }

    private String getName(StringTokenizer stringTokenizer) {
        StringBuilder stringBuilder = new StringBuilder(stringTokenizer.nextToken());
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.equals("=")) {
                break;
            }
            stringBuilder.append(nextToken);
        }
        return stringBuilder.toString().trim();
    }

    private String getValue(StringTokenizer stringTokenizer) {
        String nextToken = stringTokenizer.nextToken();
        StringBuilder stringBuilder = new StringBuilder();
        while (stringTokenizer.hasMoreTokens() && !nextToken.equals("'") && !nextToken.equals("\"")) {
            nextToken = stringTokenizer.nextToken();
        }
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken2 = stringTokenizer.nextToken();
            if (nextToken.equals(nextToken2)) {
                break;
            }
            stringBuilder.append(nextToken2);
        }
        return stringBuilder.toString();
    }
}
