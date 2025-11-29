package com.tencent.cos.xml.model.tag.pic;

import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import com.tencent.qcloud.qcloudxml.core.QCloudXml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class PicUploadResult$$XmlAdapter implements IXmlAdapter<PicUploadResult> {
    public HashMap<String, ChildElementBinder<PicUploadResult>> childElementBinders = new HashMap<>();

    /* compiled from: PicUploadResult$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.PicUploadResult$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3381a implements ChildElementBinder<PicUploadResult> {
        public C3381a(PicUploadResult$$XmlAdapter picUploadResult$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicUploadResult picUploadResult) throws IOException, XmlPullParserException {
            picUploadResult.originalInfo = (PicOriginalInfo) QCloudXml.fromXml(xmlPullParser, PicOriginalInfo.class);
        }
    }

    /* compiled from: PicUploadResult$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.PicUploadResult$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3382b implements ChildElementBinder<PicUploadResult> {
        public C3382b(PicUploadResult$$XmlAdapter picUploadResult$$XmlAdapter) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicUploadResult picUploadResult) throws IOException, XmlPullParserException {
            if (picUploadResult.processResults == null) {
                picUploadResult.processResults = new ArrayList();
            }
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    picUploadResult.processResults.add(QCloudXml.fromXml(xmlPullParser, PicObject.class));
                } else if (eventType == 3 && "ProcessResults".equalsIgnoreCase(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        }
    }

    public PicUploadResult$$XmlAdapter() {
        this.childElementBinders.put("OriginalInfo", new C3381a(this));
        this.childElementBinders.put("ProcessResults", new C3382b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public PicUploadResult fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        PicUploadResult picUploadResult = new PicUploadResult();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<PicUploadResult> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, picUploadResult);
                }
            } else if (eventType == 3 && "UploadResult".equalsIgnoreCase(xmlPullParser.getName())) {
                return picUploadResult;
            }
            eventType = xmlPullParser.next();
        }
        return picUploadResult;
    }

    public void toXml(XmlSerializer xmlSerializer, PicUploadResult picUploadResult) throws IOException, XmlPullParserException {
        if (picUploadResult != null) {
            xmlSerializer.startTag("", "UploadResult");
            PicOriginalInfo picOriginalInfo = picUploadResult.originalInfo;
            if (picOriginalInfo != null) {
                QCloudXml.toXml(xmlSerializer, picOriginalInfo);
            }
            xmlSerializer.startTag("", "ProcessResults");
            if (picUploadResult.processResults != null) {
                for (int i = 0; i < picUploadResult.processResults.size(); i++) {
                    QCloudXml.toXml(xmlSerializer, picUploadResult.processResults.get(i));
                }
            }
            xmlSerializer.endTag("", "ProcessResults");
            xmlSerializer.endTag("", "UploadResult");
        }
    }
}
