package com.tencent.cos.xml.model.tag;

import android.support.transition.Transition;
import com.tencent.cos.xml.model.tag.IntelligentTieringConfiguration;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class IntelligentTieringConfiguration$Transition$$XmlAdapter implements IXmlAdapter<IntelligentTieringConfiguration.Transition> {
    public HashMap<String, ChildElementBinder<IntelligentTieringConfiguration.Transition>> childElementBinders = new HashMap<>();

    /* compiled from: IntelligentTieringConfiguration$Transition$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.IntelligentTieringConfiguration$Transition$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3337a implements ChildElementBinder<IntelligentTieringConfiguration.Transition> {
        public C3337a(IntelligentTieringConfiguration$Transition$$XmlAdapter intelligentTieringConfiguration$Transition$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, IntelligentTieringConfiguration.Transition transition) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            transition.days = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: IntelligentTieringConfiguration$Transition$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.IntelligentTieringConfiguration$Transition$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3338b implements ChildElementBinder<IntelligentTieringConfiguration.Transition> {
        public C3338b(IntelligentTieringConfiguration$Transition$$XmlAdapter intelligentTieringConfiguration$Transition$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, IntelligentTieringConfiguration.Transition transition) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            transition.requestFrequent = Integer.parseInt(xmlPullParser.getText());
        }
    }

    public IntelligentTieringConfiguration$Transition$$XmlAdapter() {
        this.childElementBinders.put("Days", new C3337a(this));
        this.childElementBinders.put("RequestFrequent", new C3338b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public IntelligentTieringConfiguration.Transition fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        IntelligentTieringConfiguration.Transition transition = new IntelligentTieringConfiguration.Transition();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<IntelligentTieringConfiguration.Transition> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, transition);
                }
            } else if (eventType == 3 && Transition.LOG_TAG.equalsIgnoreCase(xmlPullParser.getName())) {
                return transition;
            }
            eventType = xmlPullParser.next();
        }
        return transition;
    }

    public void toXml(XmlSerializer xmlSerializer, IntelligentTieringConfiguration.Transition transition) throws IOException, XmlPullParserException {
        if (transition != null) {
            xmlSerializer.startTag("", Transition.LOG_TAG);
            xmlSerializer.startTag("", "Days");
            xmlSerializer.text(String.valueOf(transition.days));
            xmlSerializer.endTag("", "Days");
            xmlSerializer.startTag("", "RequestFrequent");
            xmlSerializer.text(String.valueOf(transition.requestFrequent));
            xmlSerializer.endTag("", "RequestFrequent");
            xmlSerializer.endTag("", Transition.LOG_TAG);
        }
    }
}
