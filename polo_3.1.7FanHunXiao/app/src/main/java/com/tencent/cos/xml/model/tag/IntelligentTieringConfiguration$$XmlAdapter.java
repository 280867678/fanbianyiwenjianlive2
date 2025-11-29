package com.tencent.cos.xml.model.tag;

import android.support.transition.Transition;
import com.tencent.cos.xml.model.tag.IntelligentTieringConfiguration;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import com.tencent.qcloud.qcloudxml.core.QCloudXml;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class IntelligentTieringConfiguration$$XmlAdapter implements IXmlAdapter<IntelligentTieringConfiguration> {
    public HashMap<String, ChildElementBinder<IntelligentTieringConfiguration>> childElementBinders = new HashMap<>();

    /* compiled from: IntelligentTieringConfiguration$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.IntelligentTieringConfiguration$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3335a implements ChildElementBinder<IntelligentTieringConfiguration> {
        public C3335a(IntelligentTieringConfiguration$$XmlAdapter intelligentTieringConfiguration$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, IntelligentTieringConfiguration intelligentTieringConfiguration) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            intelligentTieringConfiguration.status = xmlPullParser.getText();
        }
    }

    /* compiled from: IntelligentTieringConfiguration$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.IntelligentTieringConfiguration$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3336b implements ChildElementBinder<IntelligentTieringConfiguration> {
        public C3336b(IntelligentTieringConfiguration$$XmlAdapter intelligentTieringConfiguration$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, IntelligentTieringConfiguration intelligentTieringConfiguration) throws IOException, XmlPullParserException {
            intelligentTieringConfiguration.transition = (IntelligentTieringConfiguration.Transition) QCloudXml.fromXml(xmlPullParser, IntelligentTieringConfiguration.Transition.class);
        }
    }

    public IntelligentTieringConfiguration$$XmlAdapter() {
        this.childElementBinders.put("Status", new C3335a(this));
        this.childElementBinders.put(Transition.LOG_TAG, new C3336b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public IntelligentTieringConfiguration fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        IntelligentTieringConfiguration intelligentTieringConfiguration = new IntelligentTieringConfiguration();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<IntelligentTieringConfiguration> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, intelligentTieringConfiguration);
                }
            } else if (eventType == 3 && "IntelligentTieringConfiguration".equalsIgnoreCase(xmlPullParser.getName())) {
                return intelligentTieringConfiguration;
            }
            eventType = xmlPullParser.next();
        }
        return intelligentTieringConfiguration;
    }

    public void toXml(XmlSerializer xmlSerializer, IntelligentTieringConfiguration intelligentTieringConfiguration) throws IOException, XmlPullParserException {
        if (intelligentTieringConfiguration != null) {
            xmlSerializer.startTag("", "IntelligentTieringConfiguration");
            xmlSerializer.startTag("", "Status");
            xmlSerializer.text(String.valueOf(intelligentTieringConfiguration.status));
            xmlSerializer.endTag("", "Status");
            IntelligentTieringConfiguration.Transition transition = intelligentTieringConfiguration.transition;
            if (transition != null) {
                QCloudXml.toXml(xmlSerializer, transition);
            }
            xmlSerializer.endTag("", "IntelligentTieringConfiguration");
        }
    }
}
