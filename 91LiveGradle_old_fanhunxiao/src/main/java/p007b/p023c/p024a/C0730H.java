package p007b.p023c.p024a;

import android.content.Context;
import android.util.Pair;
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
import p007b.p023c.p024a.p025a.C0749a;
import p007b.p023c.p024a.p026b.C0752a;
import p007b.p023c.p024a.p028d.C0762c;
import p007b.p023c.p024a.p028d.C0763d;
import p007b.p023c.p024a.p028d.C0765f;
import p007b.p023c.p024a.p028d.C0767h;
import p007b.p023c.p024a.p028d.C0768i;
import p007b.p023c.p024a.p028d.RunnableC0771l;
import p007b.p023c.p024a.p030e.p032b.C0776a;
import p007b.p023c.p024a.p030e.p032b.C0777b;

/* renamed from: b.c.a.H */
public class C0730H {

    /* renamed from: a */
    public static String f365a = null;

    /* renamed from: b */
    public static String f366b = null;

    /* renamed from: c */
    public static String f367c = null;

    /* renamed from: d */
    public static C0730H f368d = null;

    /* renamed from: e */
    public String f369e;

    /* renamed from: f */
    public String f370f;

    /* renamed from: g */
    public Context f371g;

    /* renamed from: h */
    public AtomicBoolean f372h = new AtomicBoolean(false);

    /* renamed from: i */
    public boolean f373i = true;

    /* renamed from: j */
    public OnStateChangeListenner f374j;

    /* renamed from: k */
    public ExecutorService f375k = Executors.newFixedThreadPool(1);

    /* renamed from: l */
    public C0777b.AbstractC0779b f376l = new C0728F(this);

    static {
        System.loadLibrary("native-lib");
    }

    /* renamed from: a */
    public static C0730H m414a() {
        if (f368d == null) {
            f368d = new C0730H();
        }
        return f368d;
    }

    /* renamed from: c */
    public static String m418c() {
        return "v3.0.3.0";
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x015b  */
    /* renamed from: a */
    public Pair<String, CodeState> mo11485a(String str, String str2, int i) {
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
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, sb2.toString());
            int i3 = i < 3000 ? 3000 : i;
            synchronized (this) {
                C0768i iVar = new C0768i();
                C0767h g = iVar.mo11701g();
                C0763d f = iVar.mo11700f();
                if (f != null) {
                    f.mo11635h(NetworkType.NETWORK_WIFI == C0776a.m694a(mo11496d()) ? 0 : 1);
                }
                C0735M b = P2PUdpUtil.m3273a().mo53755b();
                if (b == null) {
                    return new Pair<>(str2, new CodeState(2001, CodeState.MSGS.MSG_SDK_IP_NOT_INIT, null));
                }
                CodeState[] codeStateArr = {null};
                C0745X x = new C0745X(b, str, str2, this.f369e, i3);
                x.mo11557g();
                long currentTimeMillis = System.currentTimeMillis();
                int d = x.mo11554d();
                C0781ea e2 = x.mo11555e();
                C0731I c = x.mo11553c();
                long f2 = x.mo11556f();
                long b2 = x.mo11551b();
                g.mo11673b(0, f2);
                if (e2 != null) {
                    g.mo11606c(e2.f620d);
                    g.mo11611e(e2.f621e);
                    g.mo11602a(e2.f622f);
                    f.mo11606c(e2.f620d);
                    f.mo11611e(e2.f621e);
                    f.mo11602a(e2.f622f);
                    if (e2.f623g.length() != 0) {
                        try {
                            URL url = new URL(e2.f623g);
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
                                g.mo11604b(str4);
                                g.mo11609d(str3);
                                f.mo11604b(str4);
                                f.mo11609d(str3);
                                if (d == 0) {
                                }
                                return pair;
                            }
                        } catch (MalformedURLException e4) {
                            e = e4;
                            str3 = null;
                            e.printStackTrace();
                            str4 = null;
                            g.mo11604b(str4);
                            g.mo11609d(str3);
                            f.mo11604b(str4);
                            f.mo11609d(str3);
                            if (d == 0) {
                            }
                            return pair;
                        }
                        g.mo11604b(str4);
                        g.mo11609d(str3);
                        f.mo11604b(str4);
                        f.mo11609d(str3);
                    }
                }
                if (d == 0) {
                    codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_TIME_OUT, CodeState.MSGS.MSG_QUERY_RESOURCE_TIME_OUT_ERR, null);
                    C0749a.m517a().onException(codeStateArr[0]);
                    pair = new Pair<>(str2, codeStateArr[0]);
                } else if (d == 3) {
                    codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_HTTP_REQUEST_ERR, null);
                    g.mo11672a(0, currentTimeMillis);
                    g.mo11671a(0, 1);
                    iVar.mo11704j();
                    C0749a.m517a().onException(codeStateArr[0]);
                    pair = new Pair<>(str2, codeStateArr[0]);
                } else {
                    int i4 = 2;
                    if (d == 4 && e2 != null) {
                        codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_HTTP_REQUEST_ERR, null);
                        iVar.mo11691b(4);
                        g.mo11672a(0, b2);
                        g.mo11671a(0, 0);
                        g.mo11673b(2, b2);
                        g.mo11672a(2, currentTimeMillis);
                        g.mo11671a(2, 1);
                        iVar.mo11704j();
                        C0749a.m517a().onException(codeStateArr[0]);
                        return new Pair<>((str2 == null || str2.length() == 0) ? e2.f623g : str2, codeStateArr[0]);
                    } else if (d == 1 && e2 != null) {
                        if (e2.f617a == 760) {
                            int i5 = e2.f618b;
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
                                iVar.mo11691b(i4);
                            }
                        } else if (e2.f617a == 770) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_TOKEN_ERROR, CodeState.MSGS.MSG_TOKEN_ERROR, null);
                            i4 = 0;
                            iVar.mo11691b(i4);
                        } else if (e2.f617a == 771) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NO_THIS_RESOURCE, CodeState.MSGS.MSG_NO_THIS_RESOURCE, null);
                        } else if (e2.f617a == 767) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ROOTNODE_NOT_EXIST, CodeState.MSGS.MSG_ROOTNODE_NOT_EXIST, null);
                        } else if (e2.f617a == 762) {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_PARAM_ERROR, CodeState.MSGS.MSG_QUERY_RESOURCE_PARAM_ERR, null);
                        } else if (e2.f617a != 760) {
                            i2 = 0;
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_UNEXPECTED_CODE_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_UNEXPECTED_CODE_ERR, null);
                            g.mo11672a(i2, currentTimeMillis);
                            g.mo11671a(i2, i2);
                            iVar.mo11704j();
                            pair = new Pair<>((str2 != null || str2.length() == 0) ? e2.f623g : str2, codeStateArr[0]);
                        }
                        i2 = 0;
                        g.mo11672a(i2, currentTimeMillis);
                        g.mo11671a(i2, i2);
                        iVar.mo11704j();
                        pair = new Pair<>((str2 != null || str2.length() == 0) ? e2.f623g : str2, codeStateArr[0]);
                    } else if (d != 2 || e2 == null || c == null) {
                        pair = new Pair<>(str2, null);
                    } else {
                        g.mo11672a(0, b2);
                        g.mo11671a(0, 0);
                        g.mo11673b(2, b2);
                        g.mo11672a(2, currentTimeMillis);
                        g.mo11671a(2, 0);
                        pair = mo11486a(str, str2, e2, c, iVar);
                    }
                }
                return pair;
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            return new Pair<>(str2, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x0194  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x024d  */
    /* renamed from: a */
    public Pair<String, CodeState> mo11486a(String str, String str2, C0781ea eaVar, C0731I i, C0768i iVar) {
        CodeState[] codeStateArr;
        char c;
        String str3;
        String str4;
        MalformedURLException e;
        String str5;
        String format;
        StringBuilder sb;
        String str6;
        StringBuilder sb2;
        int i2;
        CodeState[] codeStateArr2 = {null};
        C0763d f = iVar.mo11700f();
        try {
            RunnableC0771l.m670a().mo11712a(eaVar.f628l);
            C0762c.m584a().mo11619b(eaVar.f620d);
            iVar.mo11696c(eaVar.f620d);
            f.mo11606c(eaVar.f620d);
            f.mo11611e(eaVar.f621e);
            f.mo11602a(eaVar.f622f);
            if (eaVar.f617a == 760) {
                int i3 = eaVar.f618b;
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
                    iVar.mo11691b(i2);
                }
            }
            if (eaVar.f623g.length() != 0) {
                URL url = new URL(eaVar.f623g);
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
                f.mo11604b(sb2.toString());
                f.mo11609d(str5);
            } else {
                str5 = null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < eaVar.f629m.size(); i4++) {
                C0735M m = eaVar.f629m.get(i4);
                arrayList.add(m);
                C0765f fVar = new C0765f();
                fVar.mo11606c(eaVar.f620d);
                fVar.mo11611e(eaVar.f621e);
                fVar.mo11604b(this.f370f);
                fVar.mo11609d(str5);
                fVar.mo11602a(eaVar.f622f);
                fVar.mo11660f(m.f406g);
                fVar.mo11661g(m.f405f);
                iVar.mo11689a(m.f400a, fVar);
            }
            String str7 = DatabaseFieldConfigLoader.FIELD_NAME_INDEX;
            if (eaVar.f626j == 1) {
                sb = new StringBuilder();
                sb.append(str7);
                str6 = ".m3u8";
            } else if (eaVar.f626j == 0) {
                sb = new StringBuilder();
                sb.append(str7);
                str6 = ".mp4";
            } else {
                if (eaVar.f626j == 2) {
                    sb = new StringBuilder();
                    sb.append(str7);
                    str6 = ".flv";
                }
                String substring = (str2 != null || str2.length() == 0 || !IpfsSDK.getInstance().isCdnEnable()) ? "" : str2.substring(0, str2.lastIndexOf(47));
                format = String.format("/%s/.*", eaVar.f624h);
                if (C0757ca.m553d().mo11592b(format) == null) {
                    str3 = String.format("http://127.0.0.1:%s/%s/%s", Integer.valueOf(C0752a.f494a), eaVar.f624h, str7);
                    codeStateArr = codeStateArr2;
                } else {
                    C0750aa c2 = C0757ca.m553d().mo11594c(format);
                    if (c2 != null) {
                        try {
                            codeStateArr = codeStateArr2;
                            try {
                                c2.mo11569a(new C0742U(eaVar.f620d, eaVar.f622f, eaVar.f621e, this.f369e, eaVar.f626j, format, substring, eaVar.f624h, eaVar.f625i, arrayList, i, (long) eaVar.f630n, eaVar.f633q, eaVar.f631o, eaVar.f632p), iVar);
                                str3 = String.format("http://127.0.0.1:%s/%s/%s", Integer.valueOf(C0752a.f494a), eaVar.f624h, str7);
                            } catch (MalformedURLException e2) {
                                e = e2;
                                str4 = null;
                                e.printStackTrace();
                                c = 0;
                                codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, e);
                                str3 = str4;
                                if (str3 == null) {
                                }
                                return new Pair<>(str3, codeStateArr[c]);
                            }
                        } catch (MalformedURLException e3) {
                            e = e3;
                            codeStateArr = codeStateArr2;
                            str4 = null;
                            e.printStackTrace();
                            c = 0;
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, e);
                            str3 = str4;
                            if (str3 == null) {
                            }
                            return new Pair<>(str3, codeStateArr[c]);
                        }
                    } else {
                        codeStateArr = codeStateArr2;
                        str4 = null;
                        try {
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_NO_HANDLER, CodeState.MSGS.MSG_QUERY_RESOURCE_NO_HANDLER_ERR, null);
                            c = 0;
                        } catch (MalformedURLException e4) {
                            e = e4;
                            e.printStackTrace();
                            c = 0;
                            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, e);
                            str3 = str4;
                            if (str3 == null) {
                            }
                            return new Pair<>(str3, codeStateArr[c]);
                        }
                        str3 = str4;
                        if (str3 == null) {
                            str3 = str2;
                        }
                        return new Pair<>(str3, codeStateArr[c]);
                    }
                }
                c = 0;
                if (str3 == null) {
                }
                return new Pair<>(str3, codeStateArr[c]);
            }
            sb.append(str6);
            str7 = sb.toString();
            if (str2 != null) {
            }
            format = String.format("/%s/.*", eaVar.f624h);
            if (C0757ca.m553d().mo11592b(format) == null) {
            }
            c = 0;
        } catch (MalformedURLException e5) {
            e = e5;
            codeStateArr = codeStateArr2;
            str4 = null;
            e.printStackTrace();
            c = 0;
            codeStateArr[0] = new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, e);
            str3 = str4;
            if (str3 == null) {
            }
            return new Pair<>(str3, codeStateArr[c]);
        }
        if (str3 == null) {
        }
        return new Pair<>(str3, codeStateArr[c]);
    }

    /* renamed from: a */
    public final C0750aa mo11487a(String str) {
        try {
            String path = new URL(str).getPath();
            return C0757ca.m553d().mo11592b(String.format("/%s/.*", path.substring(1, path.lastIndexOf("/"))));
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void mo11488a(Context context, String str, String str2) {
        LogUtil.m3269i("IpfsSDKOld", "IpfsSDKOld version:v3.0.3.0");
        LogUtil.m3269i("IpfsSDKOld", "init: token = " + str + ",domain = " + str2);
        this.f371g = context.getApplicationContext();
        this.f369e = str;
        this.f370f = str2;
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        f365a = str2 + "node_mgmt/query_relaysrv";
        f366b = str2 + "node_mgmt/query_resource";
        f367c = str2 + "node_mgmt/query_resource_nodes";
        new Thread(new RunnableC0729G(this, context)).start();
    }

    /* renamed from: a */
    public void mo11489a(OnStateChangeListenner onStateChangeListenner) {
        this.f374j = onStateChangeListenner;
    }

    /* renamed from: a */
    public void mo11490a(String str, boolean z) {
        C0750aa a;
        LogUtil.m3269i("IpfsSDKOld", "EnableIPfs: " + str + ConstantUtils.PLACEHOLDER_STR_ONE + z);
        if (str != null && str.length() != 0 && (a = mo11487a(str)) != null) {
            a.mo11572a(z);
        }
    }

    /* renamed from: a */
    public void mo11491a(boolean z) {
        LogUtil.m3269i("IpfsSDKOld", "EnableIpfs: " + z);
        ArrayList<C0750aa> c = C0757ca.m553d().mo11595c();
        for (int i = 0; i < c.size(); i++) {
            c.get(i).mo11572a(z);
        }
    }

    /* renamed from: b */
    public int mo11492b(String str) {
        C0750aa a;
        LogUtil.m3269i("IpfsSDKOld", "PlayUrl:" + str);
        if (str == null || str.length() == 0 || (a = mo11487a(str)) == null) {
            return -1;
        }
        return a.mo11567a();
    }

    /* renamed from: b */
    public OnStateChangeListenner mo11493b() {
        return this.f374j;
    }

    /* renamed from: b */
    public void mo11494b(boolean z) {
        LogUtil.m3269i("IpfsSDKOld", "CDNEanble:" + z);
        this.f373i = z;
    }

    /* renamed from: c */
    public void mo11495c(String str) {
        try {
            String path = new URL(str).getPath();
            C0757ca.m553d().mo11590a(String.format("/%s/.*", path.substring(1, path.lastIndexOf("/"))));
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public Context mo11496d() {
        return this.f371g;
    }

    /* renamed from: e */
    public boolean mo11497e() {
        return this.f373i;
    }

    /* renamed from: f */
    public void mo11498f() {
        C0777b.m697a().mo11723b();
        RunnableC0771l.m670a().mo11720e();
    }

    /* renamed from: g */
    public void mo11499g() {
        C0757ca.m553d().mo11593b();
    }
}
