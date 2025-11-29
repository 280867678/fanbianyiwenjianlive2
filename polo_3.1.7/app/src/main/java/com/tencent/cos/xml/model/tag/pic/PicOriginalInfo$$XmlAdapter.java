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
    /* loaded from: classes2.dex */
    public class a implements ChildElementBinder<PicOriginalInfo> {
        public a(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picOriginalInfo.key = xmlPullParser.getText();
        }
    }

    /* compiled from: PicOriginalInfo$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements ChildElementBinder<PicOriginalInfo> {
        public b(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picOriginalInfo.location = xmlPullParser.getText();
        }
    }

    /* compiled from: PicOriginalInfo$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class c implements ChildElementBinder<PicOriginalInfo> {
        public c(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picOriginalInfo.etag = xmlPullParser.getText();
        }
    }

    /* compiled from: PicOriginalInfo$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class d implements ChildElementBinder<PicOriginalInfo> {
        public d(PicOriginalInfo$$XmlAdapter picOriginalInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicOriginalInfo picOriginalInfo) throws IOException, XmlPullParserException {
            picOriginalInfo.imageInfo = (ImageInfo) QCloudXml.fromXml(xmlPullParser, ImageInfo.class);
        }
    }

    public PicOriginalInfo$$XmlAdapter() {
        this.childElementBinders.put("Key", new a(this));
        this.childElementBinders.put(HttpHeaders.HEAD_KEY_LOCATION, new b(this));
        this.childElementBinders.put(HttpHeaders.HEAD_KEY_E_TAG, new c(this));
        this.childElementBinders.put("ImageInfo", new d(this));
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
