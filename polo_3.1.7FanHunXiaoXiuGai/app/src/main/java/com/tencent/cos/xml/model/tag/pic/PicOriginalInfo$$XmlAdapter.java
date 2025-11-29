package com.tencent.cos.xml.model.tag.pic;

import com.lzy.okgo.model.HttpHeaders;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import com.tencent.qcloud.qcloudxml.core.QCloudXml;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class PicOriginalInfo$$XmlAdapter implements IXmlAdapter<PicOriginalInfo> {
    public HashMap<String, ChildElementBinder<PicOriginalInfo>> childElementBinders = new HashMap<>();

    /* compiled from: PicOriginalInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.PicOriginalInfo$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3377a implements ChildElementBinder<PicOriginalInfo> {
        public C3377a(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picOriginalInfo.key = xmlPullParser.getText();
        }
    }

    /* compiled from: PicOriginalInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.PicOriginalInfo$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3378b implements ChildElementBinder<PicOriginalInfo> {
        public C3378b(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picOriginalInfo.location = xmlPullParser.getText();
        }
    }

    /* compiled from: PicOriginalInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.PicOriginalInfo$$XmlAdapter$c */
    /* loaded from: classes2.dex */
    public class C3379c implements ChildElementBinder<PicOriginalInfo> {
        public C3379c(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picOriginalInfo.etag = xmlPullParser.getText();
        }
    }

    /* compiled from: PicOriginalInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.PicOriginalInfo$$XmlAdapter$d */
    /* loaded from: classes2.dex */
    public class C3380d implements ChildElementBinder<PicOriginalInfo> {
        public C3380d(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            picOriginalInfo.imageInfo = (ImageInfo) QCloudXml.fromXml(xmlPullParser, ImageInfo.class);
        }
    }

    public PicOriginalInfo$$XmlAdapter() {
        this.childElementBinders.put("Key", new C3377a(this));
        this.childElementBinders.put(HttpHeaders.HEAD_KEY_LOCATION, new C3378b(this));
        this.childElementBinders.put(HttpHeaders.HEAD_KEY_E_TAG, new C3379c(this));
        this.childElementBinders.put("ImageInfo", new C3380d(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public PicOriginalInfo fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        PicOriginalInfo picOriginalInfo = new PicOriginalInfo();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<PicOriginalInfo> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, picOriginalInfo);
                }
            } else if (eventType == 3 && "OriginalInfo".equalsIgnoreCase(xmlPullParser.getName())) {
                return picOriginalInfo;
            }
            eventType = xmlPullParser.next();
        }
        return picOriginalInfo;
    }

    public void toXml(XmlSerializer xmlSerializer, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
        if (picOriginalInfo != null) {
            xmlSerializer.startTag("", "OriginalInfo");
            xmlSerializer.startTag("", "Key");
            xmlSerializer.text(String.valueOf(picOriginalInfo.key));
            xmlSerializer.endTag("", "Key");
            xmlSerializer.startTag("", HttpHeaders.HEAD_KEY_LOCATION);
            xmlSerializer.text(String.valueOf(picOriginalInfo.location));
            xmlSerializer.endTag("", HttpHeaders.HEAD_KEY_LOCATION);
            xmlSerializer.startTag("", HttpHeaders.HEAD_KEY_E_TAG);
            xmlSerializer.text(String.valueOf(picOriginalInfo.etag));
            xmlSerializer.endTag("", HttpHeaders.HEAD_KEY_E_TAG);
            ImageInfo imageInfo = picOriginalInfo.imageInfo;
            if (imageInfo != null) {
                QCloudXml.toXml(xmlSerializer, imageInfo);
            }
            xmlSerializer.endTag("", "OriginalInfo");
        }
    }
}
