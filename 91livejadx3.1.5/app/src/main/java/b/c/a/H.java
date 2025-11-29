package b.c.a;

import android.content.Context;
import android.util.Pair;
import b.c.a.d.c;
import b.c.a.d.d;
import b.c.a.d.f;
import b.c.a.d.h;
import b.c.a.d.i;
import b.c.a.d.l;
import b.c.a.e.b.a;
import b.c.a.e.b.b;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;
import com.zzz.ipfssdk.util.net.NetworkType;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class H {

    /* renamed from: a  reason: collision with root package name */
    public static String f134a = null;

    /* renamed from: b  reason: collision with root package name */
    public static String f135b = null;
    public static String c = null;
    public static H d = null;
    public String e;
    public String f;
    public Context g;
    public OnStateChangeListenner j;
    public ExecutorService k = Executors.newFixedThreadPool(1);
    public b.AbstractC0005b l = new F(this);
    public AtomicBoolean h = new AtomicBoolean(false);
    public boolean i = true;

    static {
        System.loadLibrary("native-lib");
    }

    public static H a() {
        if (d == null) {
            d = new H();
        }
        return d;
    }

    public static String c() {
        return "v3.0.3.0";
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x029b A[Catch: all -> 0x02d9, TryCatch #4 {Exception -> 0x02dc, blocks: (B:3:0x0008, B:5:0x0010, B:7:0x001b, B:11:0x0032, B:12:0x0033, B:14:0x0044, B:18:0x0053, B:19:0x0056, B:21:0x0060, B:23:0x0069, B:24:0x006f, B:26:0x0071, B:28:0x00a8, B:30:0x00ce, B:31:0x00d9, B:33:0x00e0, B:35:0x00ef, B:37:0x00fc, B:38:0x0107, B:40:0x0116, B:41:0x0120, B:45:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x0143, B:53:0x0160, B:55:0x0166, B:59:0x018e, B:61:0x0194, B:63:0x01bc, B:66:0x01c4, B:67:0x01c6, B:68:0x01ce, B:73:0x01d5, B:75:0x01db, B:77:0x01df, B:79:0x01e7, B:82:0x01f1, B:84:0x01f9, B:86:0x0203, B:88:0x020b, B:90:0x0214, B:92:0x021c, B:94:0x0226, B:96:0x022c, B:98:0x0234, B:99:0x023b, B:100:0x023f, B:102:0x0245, B:104:0x024d, B:105:0x0254, B:107:0x025a, B:109:0x0262, B:110:0x0269, B:112:0x026f, B:114:0x0277, B:115:0x027e, B:117:0x0282, B:119:0x028a, B:120:0x0290, B:122:0x029b, B:125:0x02a3, B:126:0x02a5, B:130:0x02b5, B:131:0x02d1, B:132:0x02d7), top: B:141:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013b A[Catch: all -> 0x02d9, TRY_LEAVE, TryCatch #4 {Exception -> 0x02dc, blocks: (B:3:0x0008, B:5:0x0010, B:7:0x001b, B:11:0x0032, B:12:0x0033, B:14:0x0044, B:18:0x0053, B:19:0x0056, B:21:0x0060, B:23:0x0069, B:24:0x006f, B:26:0x0071, B:28:0x00a8, B:30:0x00ce, B:31:0x00d9, B:33:0x00e0, B:35:0x00ef, B:37:0x00fc, B:38:0x0107, B:40:0x0116, B:41:0x0120, B:45:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x0143, B:53:0x0160, B:55:0x0166, B:59:0x018e, B:61:0x0194, B:63:0x01bc, B:66:0x01c4, B:67:0x01c6, B:68:0x01ce, B:73:0x01d5, B:75:0x01db, B:77:0x01df, B:79:0x01e7, B:82:0x01f1, B:84:0x01f9, B:86:0x0203, B:88:0x020b, B:90:0x0214, B:92:0x021c, B:94:0x0226, B:96:0x022c, B:98:0x0234, B:99:0x023b, B:100:0x023f, B:102:0x0245, B:104:0x024d, B:105:0x0254, B:107:0x025a, B:109:0x0262, B:110:0x0269, B:112:0x026f, B:114:0x0277, B:115:0x027e, B:117:0x0282, B:119:0x028a, B:120:0x0290, B:122:0x029b, B:125:0x02a3, B:126:0x02a5, B:130:0x02b5, B:131:0x02d1, B:132:0x02d7), top: B:141:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<String, CodeState> a(String str, String str2, int i) {
        Pair<String, CodeState> pair;
        int i2;
        String str3;
        String str4;
        MalformedURLException e;
        StringBuilder sb;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getVodResourceUrl urlName = ");
            sb2.append(str);
            sb2.append(",cdnUrl = ");
            sb2.append(str2);
            LogUtil.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
            int i3 = i < 3000 ? 3000 : i;
            synchronized (this) {
                i iVar = new i();
                h g = iVar.g();
                d f = iVar.f();
                if (f != null) {
                    f.h(NetworkType.NETWORK_WIFI == a.a(d()) ? 0 : 1);
                }
                M b2 = P2PUdpUtil.a().b();
                if (b2 == null) {
                    return new Pair<>(str2, new CodeState(2001, CodeState.MSGS.MSG_SDK_IP_NOT_INIT, null));
                }
                CodeState[] codeStateArr = {null};
                X x = new X(b2, str, str2, this.e, i3);
                x.g();
                long currentTimeMillis = System.currentTimeMillis();
                int d2 = x.d();
                ea e2 = x.e();
                I c2 = x.c();
                long f2 = x.f();
                long b3 = x.b();
                g.b(0, f2);
                if (e2 != null) {
                    g.c(e2.d);
                    g.e(e2.e);
                    g.a(e2.f);
                    f.c(e2.d);
                    f.e(e2.e);
                    f.a(e2.f);
                    if (e2.g.length() != 0) {
                        try {
                            URL url = new URL(e2.g);
                            str3 = url.getPath();
                            try {
                                if (url.getPort() != -1) {
                                    sb = new StringBuilder();
                                    sb.append(url.getProtocol());
                                    sb.append("://");
                                    sb.append(url.getHost());
                                    sb.append(":");
                                    sb.append(url.getPort());
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(url.getProtocol());
                                    sb.append("://");
                                    sb.append(url.getHost());
                                }
                                str4 = sb.toString();
                            } catch (MalformedURLException e3) {
                                e = e3;
                                e.printStackTrace();
                                str4 = null;
                                g.b(str4);
                                g.d(str3);
                                f.b(str4);
                                f.d(str3);
                                if (d2 != 0) {
                                }
                                return pair;
                            }
                        } catch (MalformedURLException e4) {
                            e = e4;
                            str3 = null;
                        }
                        g.b(str4);
                        g.d(str3);
                        f.b(str4);
                        f.d(str3);
                    }
                }
                if (d2 != 0) {
                    codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_TIME_OUT, CodeState.MSGS.MSG_QUERY_RESOURCE_TIME_OUT_ERR, null);
                    b.c.a.a.a.a().onException(codeStateArr[0]);
                    pair = new Pair<>(str2, codeStateArr[0]);
                } else if (d2 == 3) {
                    codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_HTTP_REQUEST_ERR, null);
                    g.a(0, currentTimeMillis);
                    g.a(0, 1);
                    iVar.j();
                    b.c.a.a.a.a().onException(codeStateArr[0]);
                    pair = new Pair<>(str2, codeStateArr[0]);
                } else {
                    int i4 = 2;
                    if (d2 == 4 && e2 != null) {
                        codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_HTTP_REQUEST_ERR, null);
                        iVar.b(4);
                        g.a(0, b3);
                        g.a(0, 0);
                        g.b(2, b3);
                        g.a(2, currentTimeMillis);
                        g.a(2, 1);
                        iVar.j();
                        b.c.a.a.a.a().onException(codeStateArr[0]);
                        return new Pair<>((str2 == null || str2.length() == 0) ? e2.g : str2, codeStateArr[0]);
                    } else if (d2 != 1 || e2 == null) {
                        if (d2 != 2 || e2 == null || c2 == null) {
                            pair = new Pair<>(str2, null);
                        } else {
                            g.a(0, b3);
                            g.a(0, 0);
                            g.b(2, b3);
                            g.a(2, currentTimeMillis);
                            g.a(2, 0);
                            pair = a(str, str2, e2, c2, iVar);
                        }
                    } else if (e2.f207a == 760) {
                        int i5 = e2.f208b;
                        if (i5 == 0) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NORMAL, CodeState.MSGS.MSG_QUERY_RESOURCE_NORMAL, null);
                        } else {
                            if (i5 == 1) {
                                codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_BACK2SRC_NOT_COMPLETED, CodeState.MSGS.MSG_BACK2SRC_NOT_COMPLETED, null);
                                i4 = 1;
                            } else if (i5 == 2) {
                                codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_P2P_DISABLE, CodeState.MSGS.MSG_P2P_DISABLE, null);
                            } else if (i5 == 3) {
                                codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NODE_NOT_EXIST, CodeState.MSGS.MSG_NODE_NOT_EXIST, null);
                                i4 = 3;
                            }
                            iVar.b(i4);
                        }
                        i2 = 0;
                        g.a(i2, currentTimeMillis);
                        g.a(i2, i2);
                        iVar.j();
                        pair = new Pair<>((str2 != null || str2.length() == 0) ? e2.g : str2, codeStateArr[0]);
                    } else if (e2.f207a == 770) {
                        codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_TOKEN_ERROR, CodeState.MSGS.MSG_TOKEN_ERROR, null);
                        i4 = 0;
                        iVar.b(i4);
                        i2 = 0;
                        g.a(i2, currentTimeMillis);
                        g.a(i2, i2);
                        iVar.j();
                        pair = new Pair<>((str2 != null || str2.length() == 0) ? e2.g : str2, codeStateArr[0]);
                    } else {
                        if (e2.f207a == 771) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NO_THIS_RESOURCE, CodeState.MSGS.MSG_NO_THIS_RESOURCE, null);
                        } else if (e2.f207a == 767) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ROOTNODE_NOT_EXIST, CodeState.MSGS.MSG_ROOTNODE_NOT_EXIST, null);
                        } else if (e2.f207a == 762) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_PARAM_ERROR, CodeState.MSGS.MSG_QUERY_RESOURCE_PARAM_ERR, null);
                        } else if (e2.f207a != 760) {
                            i2 = 0;
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_UNEXPECTED_CODE_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_UNEXPECTED_CODE_ERR, null);
                            g.a(i2, currentTimeMillis);
                            g.a(i2, i2);
                            iVar.j();
                            pair = new Pair<>((str2 != null || str2.length() == 0) ? e2.g : str2, codeStateArr[0]);
                        }
                        i2 = 0;
                        g.a(i2, currentTimeMillis);
                        g.a(i2, i2);
                        iVar.j();
                        pair = new Pair<>((str2 != null || str2.length() == 0) ? e2.g : str2, codeStateArr[0]);
                    }
                }
                return pair;
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            return new Pair<>(str2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0194 A[Catch: MalformedURLException -> 0x0236, TRY_ENTER, TryCatch #1 {MalformedURLException -> 0x0236, blocks: (B:3:0x0013, B:5:0x0041, B:7:0x0045, B:9:0x004c, B:11:0x0054, B:13:0x005b, B:15:0x0064, B:17:0x006b, B:18:0x0071, B:19:0x0074, B:21:0x007c, B:24:0x0091, B:26:0x00aa, B:27:0x00b5, B:28:0x00cb, B:30:0x00d7, B:31:0x00dd, B:33:0x00e5, B:36:0x0121, B:38:0x0125, B:40:0x0130, B:41:0x0134, B:43:0x0138, B:45:0x0144, B:47:0x0148, B:49:0x0154, B:51:0x015a, B:53:0x0160, B:55:0x016a, B:58:0x017d, B:61:0x0194, B:63:0x01ad, B:65:0x01b7), top: B:88:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ad A[Catch: MalformedURLException -> 0x0236, TryCatch #1 {MalformedURLException -> 0x0236, blocks: (B:3:0x0013, B:5:0x0041, B:7:0x0045, B:9:0x004c, B:11:0x0054, B:13:0x005b, B:15:0x0064, B:17:0x006b, B:18:0x0071, B:19:0x0074, B:21:0x007c, B:24:0x0091, B:26:0x00aa, B:27:0x00b5, B:28:0x00cb, B:30:0x00d7, B:31:0x00dd, B:33:0x00e5, B:36:0x0121, B:38:0x0125, B:40:0x0130, B:41:0x0134, B:43:0x0138, B:45:0x0144, B:47:0x0148, B:49:0x0154, B:51:0x015a, B:53:0x0160, B:55:0x016a, B:58:0x017d, B:61:0x0194, B:63:0x01ad, B:65:0x01b7), top: B:88:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<String, CodeState> a(String str, String str2, ea eaVar, I i, i iVar) {
        CodeState[] codeStateArr;
        char c2;
        String str3;
        String str4;
        MalformedURLException e;
        String str5;
        ArrayList arrayList;
        String str6;
        String format;
        StringBuilder sb;
        String str7;
        StringBuilder sb2;
        int i2;
        CodeState[] codeStateArr2 = {null};
        d f = iVar.f();
        try {
            l.a().a(eaVar.l);
            c.a().b(eaVar.d);
            iVar.c(eaVar.d);
            f.c(eaVar.d);
            f.e(eaVar.e);
            f.a(eaVar.f);
            if (eaVar.f207a == 760) {
                int i3 = eaVar.f208b;
                if (i3 == 0) {
                    codeStateArr2[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NORMAL, CodeState.MSGS.MSG_QUERY_RESOURCE_NORMAL, null);
                } else {
                    if (i3 == 1) {
                        codeStateArr2[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_P2P_DISABLE, CodeState.MSGS.MSG_P2P_DISABLE, null);
                        i2 = 2;
                    } else if (i3 == 3) {
                        codeStateArr2[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NODE_NOT_EXIST, CodeState.MSGS.MSG_NODE_NOT_EXIST, null);
                        i2 = 3;
                    }
                    iVar.b(i2);
                }
            }
            if (eaVar.g.length() != 0) {
                URL url = new URL(eaVar.g);
                str5 = url.getPath();
                if (url.getPort() != -1) {
                    sb2 = new StringBuilder();
                    sb2.append(url.getProtocol());
                    sb2.append("://");
                    sb2.append(url.getHost());
                    sb2.append(":");
                    sb2.append(url.getPort());
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(url.getProtocol());
                    sb2.append("://");
                    sb2.append(url.getHost());
                }
                f.b(sb2.toString());
                f.d(str5);
            } else {
                str5 = null;
            }
            arrayList = new ArrayList();
            for (int i4 = 0; i4 < eaVar.m.size(); i4++) {
                M m = eaVar.m.get(i4);
                arrayList.add(m);
                f fVar = new f();
                fVar.c(eaVar.d);
                fVar.e(eaVar.e);
                fVar.b(this.f);
                fVar.d(str5);
                fVar.a(eaVar.f);
                fVar.f(m.g);
                fVar.g(m.f);
                iVar.a(m.f144a, fVar);
            }
            str6 = DatabaseFieldConfigLoader.FIELD_NAME_INDEX;
        } catch (MalformedURLException e2) {
            e = e2;
            codeStateArr = codeStateArr2;
            str4 = null;
        }
        if (eaVar.j == 1) {
            sb = new StringBuilder();
            sb.append(str6);
            str7 = ".m3u8";
        } else if (eaVar.j == 0) {
            sb = new StringBuilder();
            sb.append(str6);
            str7 = ".mp4";
        } else {
            if (eaVar.j == 2) {
                sb = new StringBuilder();
                sb.append(str6);
                str7 = ".flv";
            }
            String substring = (str2 != null || str2.length() == 0 || !IpfsSDK.getInstance().isCdnEnable()) ? "" : str2.substring(0, str2.lastIndexOf(47));
            format = String.format("/%s/.*", eaVar.h);
            if (ca.d().b(format) == null) {
                str3 = String.format("http://127.0.0.1:%s/%s/%s", Integer.valueOf(b.c.a.b.a.f168a), eaVar.h, str6);
                codeStateArr = codeStateArr2;
            } else {
                aa c3 = ca.d().c(format);
                try {
                } catch (MalformedURLException e3) {
                    e = e3;
                }
                if (c3 != null) {
                    try {
                        String str8 = str6;
                        codeStateArr = codeStateArr2;
                        c3.a(new U(eaVar.d, eaVar.f, eaVar.e, this.e, eaVar.j, format, substring, eaVar.h, eaVar.i, arrayList, i, eaVar.n, eaVar.q, eaVar.o, eaVar.p), iVar);
                        str3 = String.format("http://127.0.0.1:%s/%s/%s", Integer.valueOf(b.c.a.b.a.f168a), eaVar.h, str8);
                    } catch (MalformedURLException e4) {
                        e = e4;
                        codeStateArr = codeStateArr2;
                        str4 = null;
                        e.printStackTrace();
                        c2 = 0;
                        codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, e);
                        str3 = str4;
                        if (str3 == null) {
                        }
                        return new Pair<>(str3, codeStateArr[c2]);
                    }
                } else {
                    codeStateArr = codeStateArr2;
                    str4 = null;
                    try {
                        codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NO_HANDLER, CodeState.MSGS.MSG_QUERY_RESOURCE_NO_HANDLER_ERR, null);
                        c2 = 0;
                    } catch (MalformedURLException e5) {
                        e = e5;
                        e.printStackTrace();
                        c2 = 0;
                        codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, e);
                        str3 = str4;
                        if (str3 == null) {
                        }
                        return new Pair<>(str3, codeStateArr[c2]);
                    }
                    str3 = str4;
                    if (str3 == null) {
                        str3 = str2;
                    }
                    return new Pair<>(str3, codeStateArr[c2]);
                }
            }
            c2 = 0;
            if (str3 == null) {
            }
            return new Pair<>(str3, codeStateArr[c2]);
        }
        sb.append(str7);
        str6 = sb.toString();
        String substring2 = (str2 != null || str2.length() == 0 || !IpfsSDK.getInstance().isCdnEnable()) ? "" : str2.substring(0, str2.lastIndexOf(47));
        format = String.format("/%s/.*", eaVar.h);
        if (ca.d().b(format) == null) {
        }
        c2 = 0;
        if (str3 == null) {
        }
        return new Pair<>(str3, codeStateArr[c2]);
    }

    public final aa a(String str) {
        try {
            String path = new URL(str).getPath();
            return ca.d().b(String.format("/%s/.*", path.substring(1, path.lastIndexOf("/"))));
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(Context context, String str, String str2) {
        LogUtil.i("IpfsSDKOld", "IpfsSDKOld version:v3.0.3.0");
        LogUtil.i("IpfsSDKOld", "init: token = " + str + ",domain = " + str2);
        this.g = context.getApplicationContext();
        this.e = str;
        this.f = str2;
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        f134a = str2 + "node_mgmt/query_relaysrv";
        f135b = str2 + "node_mgmt/query_resource";
        c = str2 + "node_mgmt/query_resource_nodes";
        new Thread(new G(this, context)).start();
    }

    public void a(OnStateChangeListenner onStateChangeListenner) {
        this.j = onStateChangeListenner;
    }

    public void a(String str, boolean z) {
        aa a2;
        LogUtil.i("IpfsSDKOld", "EnableIPfs: " + str + ConstantUtils.PLACEHOLDER_STR_ONE + z);
        if (str != null && str.length() != 0 && (a2 = a(str)) != null) {
            a2.a(z);
        }
    }

    public void a(boolean z) {
        LogUtil.i("IpfsSDKOld", "EnableIpfs: " + z);
        ArrayList<aa> c2 = ca.d().c();
        for (int i = 0; i < c2.size(); i++) {
            c2.get(i).a(z);
        }
    }

    public int b(String str) {
        aa a2;
        LogUtil.i("IpfsSDKOld", "PlayUrl:" + str);
        if (str == null || str.length() == 0 || (a2 = a(str)) == null) {
            return -1;
        }
        return a2.a();
    }

    public OnStateChangeListenner b() {
        return this.j;
    }

    public void b(boolean z) {
        LogUtil.i("IpfsSDKOld", "CDNEanble:" + z);
        this.i = z;
    }

    public void c(String str) {
        try {
            String path = new URL(str).getPath();
            ca.d().a(String.format("/%s/.*", path.substring(1, path.lastIndexOf("/"))));
            try {
                Thread.sleep(300L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
        }
    }

    public Context d() {
        return this.g;
    }

    public boolean e() {
        return this.i;
    }

    public void f() {
        b.a().b();
        l.a().e();
    }

    public void g() {
        ca.d().b();
    }
}
