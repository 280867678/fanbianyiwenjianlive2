package org.dom4j.tree;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20445q;

/* loaded from: classes.dex */
public abstract class AbstractProcessingInstruction extends AbstractNode implements AbstractC20443o {
    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 7;
    }

    @Override // org.dom4j.AbstractC20443o
    public boolean removeValue(String str) {
        return false;
    }

    @Override // org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "processing-instruction()";
        }
        return parent.getPath(iVar) + "/processing-instruction()";
    }

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "processing-instruction()";
        }
        return parent.getUniquePath(iVar) + "/processing-instruction()";
    }

    public String toString() {
        return super.toString() + " [ProcessingInstruction: &" + getName() + ";]";
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        return "<?" + getName() + ConstantUtils.PLACEHOLDER_STR_ONE + getText() + "?>";
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        writer.write("<?");
        writer.write(getName());
        writer.write(ConstantUtils.PLACEHOLDER_STR_ONE);
        writer.write(getText());
        writer.write("?>");
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6146a(this);
    }

    @Override // org.dom4j.AbstractC20443o
    public void setValue(String str, String str2) {
        throw new UnsupportedOperationException("This PI is read-only and cannot be modified");
    }

    @Override // org.dom4j.AbstractC20443o
    public void setValues(Map<String, String> map) {
        throw new UnsupportedOperationException("This PI is read-only and cannot be modified");
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getName() {
        return getTarget();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setName(String str) {
        setTarget(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String toString(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\" ");
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> parseValues(String str) {
        HashMap hashMap = new HashMap();
        StringTokenizer stringTokenizer = new StringTokenizer(str, " ='\"", true);
        while (stringTokenizer.hasMoreTokens()) {
            String a = m6116a(stringTokenizer);
            if (stringTokenizer.hasMoreTokens()) {
                hashMap.put(a, m6115b(stringTokenizer));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private String m6116a(StringTokenizer stringTokenizer) {
        StringBuilder sb = new StringBuilder(stringTokenizer.nextToken());
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.equals("=")) {
                break;
            }
            sb.append(nextToken);
        }
        return sb.toString().trim();
    }

    /* renamed from: b */
    private String m6115b(StringTokenizer stringTokenizer) {
        String nextToken = stringTokenizer.nextToken();
        StringBuilder sb = new StringBuilder();
        while (stringTokenizer.hasMoreTokens() && !nextToken.equals("'") && !nextToken.equals("\"")) {
            nextToken = stringTokenizer.nextToken();
        }
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken2 = stringTokenizer.nextToken();
            if (nextToken.equals(nextToken2)) {
                break;
            }
            sb.append(nextToken2);
        }
        return sb.toString();
    }
}
