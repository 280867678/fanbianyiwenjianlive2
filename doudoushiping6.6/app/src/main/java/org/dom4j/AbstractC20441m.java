package org.dom4j;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

/* renamed from: org.dom4j.m */
/* loaded from: classes.dex */
public interface AbstractC20441m extends Cloneable {

    /* renamed from: a */
    public static final short f62980a = 0;

    /* renamed from: b */
    public static final short f62981b = 1;

    /* renamed from: c */
    public static final short f62982c = 2;

    /* renamed from: d */
    public static final short f62983d = 3;

    /* renamed from: e */
    public static final short f62984e = 4;

    /* renamed from: f */
    public static final short f62985f = 5;

    /* renamed from: g */
    public static final short f62986g = 7;

    /* renamed from: h */
    public static final short f62987h = 8;

    /* renamed from: i */
    public static final short f62988i = 9;

    /* renamed from: j */
    public static final short f62989j = 10;

    /* renamed from: k */
    public static final short f62990k = 13;

    /* renamed from: l */
    public static final short f62991l = 14;

    /* renamed from: m */
    public static final short f62992m = 14;

    void accept(AbstractC20445q qVar);

    String asXML();

    AbstractC20441m asXPathResult(AbstractC20395i iVar);

    Object clone();

    AbstractC20447s createXPath(String str) throws InvalidXPathException;

    AbstractC20441m detach();

    AbstractC20392f getDocument();

    String getName();

    short getNodeType();

    String getNodeTypeName();

    AbstractC20395i getParent();

    String getPath();

    String getPath(AbstractC20395i iVar);

    String getStringValue();

    String getText();

    String getUniquePath();

    String getUniquePath(AbstractC20395i iVar);

    boolean hasContent();

    boolean isReadOnly();

    boolean matches(String str);

    Number numberValueOf(String str);

    List<AbstractC20441m> selectNodes(String str);

    List<AbstractC20441m> selectNodes(String str, String str2);

    List<AbstractC20441m> selectNodes(String str, String str2, boolean z);

    Object selectObject(String str);

    AbstractC20441m selectSingleNode(String str);

    void setDocument(AbstractC20392f fVar);

    void setName(String str);

    void setParent(AbstractC20395i iVar);

    void setText(String str);

    boolean supportsParent();

    String valueOf(String str);

    void write(Writer writer) throws IOException;
}
