package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileProvider;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* renamed from: com.amap.api.a.a.dp */
/* loaded from: classes.dex */
public class BaseTileProvider implements TileProvider {

    /* renamed from: a */
    Random f9340a = new Random();

    /* renamed from: b */
    private final int f9341b;

    /* renamed from: c */
    private final int f9342c;

    /* renamed from: d */
    private MapConfig f9343d;

    public BaseTileProvider(int i, int i2, MapConfig mapConfig) {
        this.f9341b = i;
        this.f9342c = i2;
        this.f9343d = mapConfig;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int i, int i2, int i3) {
        try {
            byte[] a = m15574a(i, i2, i3, this.f9343d != null ? this.f9343d.getMapLanguage() : "zh_cn");
            if (a == null) {
                return NO_TILE;
            }
            return Tile.obtain(this.f9341b, this.f9342c, a);
        } catch (IOException unused) {
            return NO_TILE;
        }
    }

    /* renamed from: a */
    private byte[] m15574a(int i, int i2, int i3, String str) throws IOException {
        try {
            return new C2032a(i, i2, i3, str).makeHttpRequest();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.amap.api.maps.model.TileProvider
    public int getTileWidth() {
        return this.f9341b;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public int getTileHeight() {
        return this.f9342c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseTileProvider.java */
    /* renamed from: com.amap.api.a.a.dp$a */
    /* loaded from: classes.dex */
    public class C2032a extends AbstractAMapRequest {

        /* renamed from: e */
        private int f9345e;

        /* renamed from: f */
        private int f9346f;

        /* renamed from: g */
        private int f9347g;

        /* renamed from: h */
        private String f9348h;

        /* renamed from: i */
        private String f9349i;

        @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getParams() {
            return null;
        }

        public C2032a(int i, int i2, int i3, String str) {
            this.f9349i = "";
            this.f9345e = i;
            this.f9346f = i2;
            this.f9347g = i3;
            this.f9348h = str;
            this.f9349i = m15570d();
            setProxy(ProxyUtil.m14924a(MapFragmentDelegateImp.f10817a));
            setConnectionTimeout(GLMapStaticValue.TMC_REFRESH_TIMELIMIT);
            setSoTimeout(50000);
        }

        @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getRequestHead() {
            Hashtable hashtable = new Hashtable(16);
            hashtable.put(HttpConstants.Header.USER_AGENT, ConfigableConst.f10687c);
            hashtable.put("Accept-Encoding", "gzip");
            hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "6.5.0", "3dmap"));
            hashtable.put("x-INFO", ClientInfo.m15025a(MapFragmentDelegateImp.f10817a));
            hashtable.put("key", AppInfo.m15053f(MapFragmentDelegateImp.f10817a));
            hashtable.put("logversion", "2.1");
            return hashtable;
        }

        /* renamed from: a */
        private String m15573a() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=");
            stringBuffer.append(AppInfo.m15053f(MapFragmentDelegateImp.f10817a));
            stringBuffer.append("&channel=amapapi");
            if (RegionUtil.m15470a(this.f9345e, this.f9346f, this.f9347g) || this.f9347g < 7) {
                stringBuffer.append("&z=");
                stringBuffer.append(this.f9347g);
                stringBuffer.append("&x=");
                stringBuffer.append(this.f9345e);
                stringBuffer.append("&y=");
                stringBuffer.append(this.f9346f);
                stringBuffer.append("&lang=en&size=1&scale=1&style=7");
            } else if (MapsInitializer.isLoadWorldGridMap()) {
                stringBuffer.append("&x=");
                stringBuffer.append(this.f9345e);
                stringBuffer.append("&y=");
                stringBuffer.append(this.f9346f);
                stringBuffer.append("&z=");
                stringBuffer.append(this.f9347g);
                stringBuffer.append("&ds=0");
                stringBuffer.append("&dpitype=webrd");
                stringBuffer.append("&lang=");
                stringBuffer.append(this.f9348h);
                stringBuffer.append("&scale=2");
            }
            String stringBuffer2 = stringBuffer.toString();
            String a = m15572a(stringBuffer2);
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(stringBuffer2);
            String a2 = ClientInfo.m15026a();
            stringBuffer3.append("&ts=" + a2);
            stringBuffer3.append("&scode=" + ClientInfo.m15022a(MapFragmentDelegateImp.f10817a, a2, a));
            return stringBuffer3.toString();
        }

        /* renamed from: a */
        private String m15572a(String str) {
            String[] split = str.split(ContainerUtils.FIELD_DELIMITER);
            Arrays.sort(split);
            StringBuffer stringBuffer = new StringBuffer();
            for (String str2 : split) {
                stringBuffer.append(m15571b(str2));
                stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
            }
            String stringBuffer2 = stringBuffer.toString();
            return stringBuffer2.length() > 1 ? (String) stringBuffer2.subSequence(0, stringBuffer2.length() - 1) : str;
        }

        /* renamed from: b */
        private String m15571b(String str) {
            if (str == null) {
                return str;
            }
            try {
                return URLDecoder.decode(str, "utf-8");
            } catch (UnsupportedEncodingException e) {
                SDKLogHandler.m14807c(e, "AbstractProtocalHandler", "strReEncoder");
                return "";
            } catch (Exception e2) {
                SDKLogHandler.m14807c(e2, "AbstractProtocalHandler", "strReEncoderException");
                return "";
            }
        }

        /* renamed from: d */
        private String m15570d() {
            if (RegionUtil.m15470a(this.f9345e, this.f9346f, this.f9347g) || this.f9347g < 7) {
                return String.format(Locale.US, "http://wprd0%d.is.autonavi.com/appmaptile?", Integer.valueOf((BaseTileProvider.this.f9340a.nextInt(BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH) % 4) + 1));
            }
            if (MapsInitializer.isLoadWorldGridMap()) {
                return "http://restapi.amap.com/v4/gridmap?";
            }
            return null;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public String getURL() {
            if (TextUtils.isEmpty(this.f9349i)) {
                return null;
            }
            return this.f9349i + m15573a();
        }
    }
}
