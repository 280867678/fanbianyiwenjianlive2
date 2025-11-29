package com.wilbur.clingdemo.p438c;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.wilbur.clingdemo.Application;
import com.wilbur.clingdemo.p436a.C16595a;
import com.wilbur.clingdemo.p436a.C16596b;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import org.fourthline.cling.binding.annotations.AnnotationLocalServiceBinder;
import org.fourthline.cling.model.DefaultServiceManager;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.fourthline.cling.model.meta.DeviceIdentity;
import org.fourthline.cling.model.meta.Icon;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.ManufacturerDetails;
import org.fourthline.cling.model.meta.ModelDetails;
import org.fourthline.cling.model.types.UDADeviceType;
import org.fourthline.cling.model.types.UDN;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;

/* renamed from: com.wilbur.clingdemo.c.e */
/* loaded from: classes5.dex */
public class C16619e {

    /* renamed from: a */
    public static final int f52241a = 8193;

    /* renamed from: b */
    public static final String f52242b = "MSI MediaServer";

    /* renamed from: c */
    public static final String f52243c = "MSI MediaRenderer";

    /* renamed from: f */
    private static final String f52244f = "MediaServer";

    /* renamed from: g */
    private static final int f52245g = 1;

    /* renamed from: h */
    private static final String f52246h = "MediaServer";

    /* renamed from: d */
    private UDN f52247d = C16596b.m22299b("GNaP-MediaServer");

    /* renamed from: e */
    private LocalDevice f52248e;

    /* renamed from: i */
    private Context f52249i;

    public C16619e(Context context) throws ValidationException {
        this.f52249i = context;
        UDADeviceType uDADeviceType = new UDADeviceType("MediaServer", 1);
        DeviceDetails deviceDetails = new DeviceDetails("DMS  (" + Build.MODEL + ")", new ManufacturerDetails(Build.MANUFACTURER), new ModelDetails(Build.MODEL, f52242b, "v1"));
        LocalService read = new AnnotationLocalServiceBinder().read(C16611a.class);
        read.setManager(new DefaultServiceManager(read, C16611a.class));
        this.f52248e = new LocalDevice(new DeviceIdentity(this.f52247d), uDADeviceType, deviceDetails, m22196c(), read);
        Log.v("MediaServer", "MediaServer device created: ");
        Log.v("MediaServer", "friendly name: " + deviceDetails.getFriendlyName());
        Log.v("MediaServer", "manufacturer: " + deviceDetails.getManufacturerDetails().getManufacturer());
        Log.v("MediaServer", "model: " + deviceDetails.getModelDetails().getModelName());
        try {
            new C16614d(f52241a);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("MediaServer", "Couldn't start server:\n" + e);
        }
        Log.e("MediaServer", "Started Http Server on port 8193");
    }

    /* renamed from: a */
    public LocalDevice m22198a() {
        return this.f52248e;
    }

    /* renamed from: b */
    public static String m22197b() {
        return Application.getHostAddress() + C16737c.f52579I + f52241a;
    }

    /* renamed from: c */
    protected Icon m22196c() {
        try {
            return new Icon(DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG, 48, 48, 32, "msi.png", this.f52249i.getResources().getAssets().open(C16595a.f52134b));
        } catch (IOException unused) {
            Log.w("MediaServer", "createDefaultDeviceIcon IOException");
            return null;
        }
    }
}
