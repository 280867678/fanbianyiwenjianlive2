package com.wilbur.clingdemo;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.tomatolive.library.utils.ConstantUtils;
import com.wilbur.clingdemo.p436a.C16597c;
import com.wilbur.clingdemo.p437b.C16609c;
import com.wilbur.clingdemo.p439d.C16620a;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import org.eclipse.jetty.util.C20975u;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.model.types.UDAServiceType;
import org.fourthline.cling.registry.DefaultRegistryListener;
import org.fourthline.cling.registry.Registry;
import org.fourthline.cling.support.avtransport.callback.AbstractC21029Play;
import org.fourthline.cling.support.avtransport.callback.Seek;
import org.fourthline.cling.support.avtransport.callback.SetAVTransportURI;
import org.fourthline.cling.support.avtransport.callback.Stop;
import org.fourthline.cling.support.model.DIDLObject;
import org.fourthline.cling.support.model.ProtocolInfo;
import org.fourthline.cling.support.model.Res;
import org.fourthline.cling.support.model.item.AudioItem;
import org.fourthline.cling.support.model.item.ImageItem;
import org.fourthline.cling.support.model.item.VideoItem;
import org.seamless.util.C21483e;

/* renamed from: com.wilbur.clingdemo.b */
/* loaded from: classes5.dex */
public class C16598b {

    /* renamed from: a */
    public static final int f52143a = 1;

    /* renamed from: b */
    public static final int f52144b = 2;

    /* renamed from: c */
    public static final int f52145c = 3;

    /* renamed from: d */
    public static final int f52146d = 4;

    /* renamed from: e */
    public static final int f52147e = 5;

    /* renamed from: f */
    public static final int f52148f = 0;

    /* renamed from: g */
    public static final int f52149g = 1;

    /* renamed from: h */
    public static final int f52150h = 2;

    /* renamed from: j */
    public static final ServiceType f52151j = new UDAServiceType("AVTransport");

    /* renamed from: k */
    private static final String f52152k = "ClingService";

    /* renamed from: l */
    private static C16598b f52153l = null;

    /* renamed from: r */
    private static int f52154r = 0;

    /* renamed from: s */
    private static final String f52155s = "</DIDL-Lite>";

    /* renamed from: t */
    private static final String f52156t = "<?xml version=\"1.0\"?><DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\" xmlns:dlna=\"urn:schemas-dlna-org:metadata-1-0/\">";

    /* renamed from: m */
    private List<Device> f52158m;

    /* renamed from: n */
    private Handler f52159n;

    /* renamed from: o */
    private Context f52160o;

    /* renamed from: p */
    private C16620a f52161p;

    /* renamed from: q */
    private ControlPoint f52162q;

    /* renamed from: w */
    private int f52165w;

    /* renamed from: x */
    private Device f52166x;

    /* renamed from: y */
    private AbstractC16606b f52167y;

    /* renamed from: u */
    private String f52163u = "http://video19.ifeng.com/video07/2013/11/11/281708-102-007-1138.mp4";

    /* renamed from: v */
    private String f52164v = "";

    /* renamed from: i */
    public int f52157i = 0;

    /* renamed from: com.wilbur.clingdemo.b$b */
    /* loaded from: classes5.dex */
    public interface AbstractC16606b {
        /* renamed from: a */
        void mo22244a();

        /* renamed from: b */
        void mo22238b();

        /* renamed from: c */
        void mo22235c();
    }

    /* renamed from: a */
    public static C16598b m22283a() {
        if (f52153l == null) {
            f52153l = new C16598b();
            f52153l.f52158m = new ArrayList();
        }
        return f52153l;
    }

    /* renamed from: a */
    public void m22279a(String str) {
        for (Device device : this.f52158m) {
            Log.i(f52152k, "setCurrentSelectedDevice deviceId:" + str + "    d.getDetails().getSerialNumber():" + device.getDetails().getSerialNumber());
            if (device.getDetails().getBaseURL() != null) {
                if (device.getDetails().getBaseURL().toString().equals(str)) {
                    this.f52166x = device;
                    return;
                }
            } else if (device.getDetails().getFriendlyName().toString().equals(str)) {
                this.f52166x = device;
                return;
            }
        }
    }

    private C16598b() {
    }

    /* renamed from: b */
    public List<Device> m22273b() {
        return this.f52158m;
    }

    /* renamed from: c */
    public boolean m22270c() {
        return this.f52158m.size() > 0;
    }

    /* renamed from: a */
    public void m22277a(String str, int i, AbstractC16606b bVar) {
        this.f52165w = i;
        this.f52163u = str;
        this.f52167y = bVar;
        if (this.f52166x != null) {
            m22264f();
        }
    }

    /* renamed from: a */
    public void m22281a(Context context, Handler handler) {
        Log.i(f52152k, "deviceAdded  init managerDLNA:" + this.f52161p);
        this.f52159n = handler;
        if (this.f52161p == null) {
            this.f52161p = new C16620a(context, new C16605a());
            this.f52161p.m22181d();
            context.bindService(new Intent(context, AndroidUpnpServiceImpl.class), this.f52161p.m22183c(), 1);
        }
    }

    /* renamed from: com.wilbur.clingdemo.b$a */
    /* loaded from: classes5.dex */
    public class C16605a extends DefaultRegistryListener {
        public C16605a() {
        }

        @Override // org.fourthline.cling.registry.DefaultRegistryListener
        public void deviceAdded(Registry registry, Device device) {
            super.deviceAdded(registry, device);
            if (device.getDetails().getBaseURL() != null) {
                C16598b.this.f52158m.add(device);
            }
            Log.i(C16598b.f52152k, "deviceAdded  device:" + device + ConstantUtils.PLACEHOLDER_STR_TWO);
        }

        @Override // org.fourthline.cling.registry.DefaultRegistryListener
        public void deviceRemoved(Registry registry, Device device) {
            super.deviceRemoved(registry, device);
            Log.i(C16598b.f52152k, "deviceRemoved device:" + device);
            C16598b.this.f52158m.remove(device);
            int unused = C16598b.f52154r = 0;
            if (C16598b.this.f52167y != null) {
                C16598b.this.f52167y.mo22235c();
            }
        }

        @Override // org.fourthline.cling.registry.DefaultRegistryListener, org.fourthline.cling.registry.RegistryListener
        public void remoteDeviceDiscoveryStarted(Registry registry, RemoteDevice remoteDevice) {
            super.remoteDeviceDiscoveryStarted(registry, remoteDevice);
        }
    }

    /* renamed from: c */
    private String m22269c(int i) {
        int i2 = i / 1000;
        return String.format("%02d:%02d:%02d", Integer.valueOf(i2 / 3600), Integer.valueOf((i2 / 60) % 60), Integer.valueOf(i2 % 60));
    }

    /* renamed from: a */
    public void m22282a(final int i) {
        if (f52154r == 1) {
            Service findService = this.f52166x.findService(f52151j);
            if (!C16597c.m22290a(findService) && !C16597c.m22290a(this.f52162q)) {
                this.f52162q.execute(new Seek(findService, m22269c(i)) { // from class: com.wilbur.clingdemo.b.1
                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        Log.i(C16598b.f52152k, " seek failure target:" + i);
                    }

                    @Override // org.fourthline.cling.support.avtransport.callback.Seek, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        super.success(actionInvocation);
                        Log.i(C16598b.f52152k, " seek success target:" + i);
                    }
                });
            }
        }
    }

    /* renamed from: d */
    public void m22267d() {
        if (f52154r == 1) {
            Service findService = this.f52166x.findService(f52151j);
            if (!C16597c.m22290a(findService) && !C16597c.m22290a(this.f52162q)) {
                this.f52162q.execute(new Stop(findService) { // from class: com.wilbur.clingdemo.b.2
                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        Log.i(C16598b.f52152k, "stop failure");
                    }

                    @Override // org.fourthline.cling.support.avtransport.callback.Stop, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        super.success(actionInvocation);
                        int unused = C16598b.f52154r = 3;
                        Log.i(C16598b.f52152k, "stop success");
                    }
                });
            }
        }
    }

    /* renamed from: f */
    private void m22264f() {
        if (f52154r == 2) {
            Service findService = this.f52166x.findService(f52151j);
            if (!C16597c.m22290a(findService) && !C16597c.m22290a(this.f52162q)) {
                this.f52162q.execute(new AbstractC21029Play(findService) { // from class: com.wilbur.clingdemo.b.3
                    @Override // org.fourthline.cling.support.avtransport.callback.AbstractC21029Play, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        super.success(actionInvocation);
                        int unused = C16598b.f52154r = 1;
                        if (C16598b.this.f52167y != null) {
                            C16598b.this.f52167y.mo22244a();
                        }
                        if (C16598b.this.f52165w != 0) {
                            C16598b.this.f52159n.postDelayed(new Runnable() { // from class: com.wilbur.clingdemo.b.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C16598b.this.m22282a(C16598b.this.f52165w);
                                }
                            }, 500L);
                        }
                    }

                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        int unused = C16598b.f52154r = 5;
                        if (C16598b.this.f52167y != null) {
                            C16598b.this.f52167y.mo22238b();
                        }
                    }
                });
                return;
            }
            return;
        }
        this.f52157i = 1;
        m22278a(this.f52163u, this.f52157i);
    }

    /* renamed from: a */
    private void m22278a(String str, int i) {
        if (str.contains(C20975u.f65392a)) {
            str = str.replace(C20975u.f65392a, m22274a(true));
        }
        if (!C16597c.m22290a((Object) str)) {
            String a = m22276a(str, "id", "name", "0", i);
            Service findService = this.f52166x.findService(f52151j);
            if (!C16597c.m22290a(findService)) {
                this.f52162q = this.f52161p.m22195a();
                if (!C16597c.m22290a(this.f52162q)) {
                    this.f52162q.execute(new SetAVTransportURI(findService, str, a) { // from class: com.wilbur.clingdemo.b.4
                        @Override // org.fourthline.cling.support.avtransport.callback.SetAVTransportURI, org.fourthline.cling.controlpoint.ActionCallback
                        public void success(ActionInvocation actionInvocation) {
                            super.success(actionInvocation);
                            int unused = C16598b.f52154r = 1;
                            if (C16598b.this.f52167y != null) {
                                C16598b.this.f52167y.mo22244a();
                            }
                            if (C16598b.this.f52165w != 0) {
                                C16598b.this.f52159n.postDelayed(new Runnable() { // from class: com.wilbur.clingdemo.b.4.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C16598b.this.m22282a(C16598b.this.f52165w);
                                    }
                                }, 500L);
                            }
                        }

                        @Override // org.fourthline.cling.controlpoint.ActionCallback
                        public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str2) {
                            Log.e(C16598b.f52152k, "play error:" + str2);
                            int unused = C16598b.f52154r = 5;
                            if (C16598b.this.f52167y != null) {
                                C16598b.this.f52167y.mo22238b();
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    private String m22276a(String str, String str2, String str3, String str4, int i) {
        String str5;
        Res res = new Res(new C21483e("*", "*"), (Long) 0L, str);
        if (i == 0) {
            str5 = m22275a(new ImageItem(str2, "0", str3, "unknow", res));
        } else if (i != 1) {
            str5 = i != 2 ? null : m22275a(new AudioItem(str2, "0", str3, "unknow", res));
        } else {
            str5 = m22275a(new VideoItem(str2, "0", str3, "unknow", res));
        }
        Log.e(f52152k, "metadata: " + str5);
        return str5;
    }

    /* renamed from: a */
    private String m22275a(DIDLObject dIDLObject) {
        StringBuilder sb = new StringBuilder();
        sb.append(f52156t);
        Object[] objArr = new Object[3];
        objArr[0] = dIDLObject.getId();
        objArr[1] = dIDLObject.getParentID();
        objArr[2] = dIDLObject.isRestricted() ? "1" : "0";
        sb.append(String.format("<item id=\"%s\" parentID=\"%s\" restricted=\"%s\">", objArr));
        sb.append(String.format("<dc:title>%s</dc:title>", dIDLObject.getTitle()));
        String creator = dIDLObject.getCreator();
        if (creator != null) {
            creator = creator.replaceAll("<", AbstractC17582d.f55805a).replaceAll(">", AbstractC17582d.f55805a);
        }
        sb.append(String.format("<upnp:artist>%s</upnp:artist>", creator));
        sb.append(String.format("<upnp:class>%s</upnp:class>", dIDLObject.getClazz().getValue()));
        sb.append(String.format("<dc:date>%s</dc:date>", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(new Date())));
        Res firstResource = dIDLObject.getFirstResource();
        if (firstResource != null) {
            ProtocolInfo protocolInfo = firstResource.getProtocolInfo();
            String str = "";
            String format = protocolInfo != null ? String.format("protocolInfo=\"%s:%s:%s:%s\"", protocolInfo.getProtocol(), protocolInfo.getNetwork(), protocolInfo.getContentFormatMimeType(), protocolInfo.getAdditionalInfo()) : str;
            Log.e(f52152k, "protocolinfo: " + format);
            String format2 = (firstResource.getResolution() == null || firstResource.getResolution().length() <= 0) ? str : String.format("resolution=\"%s\"", firstResource.getResolution());
            if (firstResource.getDuration() != null && firstResource.getDuration().length() > 0) {
                str = String.format("duration=\"%s\"", firstResource.getDuration());
            }
            sb.append(String.format("<res %s %s %s>", format, format2, str));
            sb.append(firstResource.getValue());
            sb.append("</res>");
        }
        sb.append("</item>");
        sb.append(f52155s);
        return sb.toString();
    }

    /* renamed from: e */
    public List<C16609c> m22265e() {
        ArrayList arrayList = new ArrayList();
        for (Device device : this.f52158m) {
            arrayList.add(C16597c.m22288a(device));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m22274a(boolean z) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        boolean z2 = inetAddress instanceof Inet4Address;
                        if (z) {
                            if (z2) {
                                return upperCase;
                            }
                        } else if (!z2) {
                            int indexOf = upperCase.indexOf(37);
                            return indexOf < 0 ? upperCase : upperCase.substring(0, indexOf);
                        }
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }
}
