package com.tencent.cos.xml.model.tag;

import com.tencent.cos.xml.model.tag.Tagging;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import com.tencent.qcloud.qcloudxml.core.QCloudXml;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class Tagging$$XmlAdapter implements IXmlAdapter<Tagging> {
    public HashMap<String, ChildElementBinder<Tagging>> childElementBinders = new HashMap<>();

    /* compiled from: Tagging$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements ChildElementBinder<Tagging> {
        public a(Tagging$$XmlAdapter tagging$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, Tagging tagging) throws IOException, XmlPullParserException {
            tagging.tagSet = (Tagging.TagSet) QCloudXml.fromXml(xmlPullParser, Tagging.TagSet.class);
        }
    }

    public Tagging$$XmlAdapter() {
        this.childElementBinders.put("TagSet", new a(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public Tagging fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        Tagging tagging = new Tagging();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<Tagging> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, tagging);
                }
            } else if (eventType == 3 && "Tagging".equalsIgnoreCase(xmlPullParser.getName())) {
                return tagging;
            }
            eventType = xmlPullParser.next();
        }
        return tagging;
    }

    public void toXml(XmlSerializer xmlSerializer, Tagging tagging) throws IOException, XmlPullParserException {
        if (tagging != null) {
            xmlSerializer.startTag("", "Tagging");
            Tagging.TagSet tagSet = tagging.tagSet;
            if (tagSet != null) {
                QCloudXml.toXml(xmlSerializer, tagSet);
            }
            xmlSerializer.endTag("", "Tagging");
        }
    }
}
