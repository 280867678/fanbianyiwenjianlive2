package com.tencent.cos.xml.model.tag;

import com.tencent.cos.xml.model.tag.Tagging;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class Tagging$Tag$$XmlAdapter implements IXmlAdapter<Tagging.Tag> {
    public HashMap<String, ChildElementBinder<Tagging.Tag>> childElementBinders = new HashMap<>();

    /* compiled from: Tagging$Tag$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.Tagging$Tag$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3350a implements ChildElementBinder<Tagging.Tag> {
        public C3350a(Tagging$Tag$$XmlAdapter tagging$Tag$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, Tagging.Tag tag) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            tag.key = xmlPullParser.getText();
        }
    }

    /* compiled from: Tagging$Tag$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.Tagging$Tag$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3351b implements ChildElementBinder<Tagging.Tag> {
        public C3351b(Tagging$Tag$$XmlAdapter tagging$Tag$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, Tagging.Tag tag) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            tag.value = xmlPullParser.getText();
        }
    }

    public Tagging$Tag$$XmlAdapter() {
        this.childElementBinders.put("Key", new C3350a(this));
        this.childElementBinders.put("Value", new C3351b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public Tagging.Tag fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        Tagging.Tag tag = new Tagging.Tag();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<Tagging.Tag> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, tag);
                }
            } else if (eventType == 3 && "Tag".equalsIgnoreCase(xmlPullParser.getName())) {
                return tag;
            }
            eventType = xmlPullParser.next();
        }
        return tag;
    }

    public void toXml(XmlSerializer xmlSerializer, Tagging.Tag tag) throws IOException, XmlPullParserException {
        if (tag != null) {
            xmlSerializer.startTag("", "Tag");
            xmlSerializer.startTag("", "Key");
            xmlSerializer.text(String.valueOf(tag.key));
            xmlSerializer.endTag("", "Key");
            xmlSerializer.startTag("", "Value");
            xmlSerializer.text(String.valueOf(tag.value));
            xmlSerializer.endTag("", "Value");
            xmlSerializer.endTag("", "Tag");
        }
    }
}
