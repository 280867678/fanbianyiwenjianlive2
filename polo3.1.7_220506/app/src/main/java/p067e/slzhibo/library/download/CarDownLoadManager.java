package p067e.slzhibo.library.download;

import android.text.TextUtils;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarDownloadListEntity;
import com.slzhibo.library.utils.GsonUtils;
import java.io.File;
import java.util.Iterator;
import p067e.slzhibo.library.utils.C6014k;

/* renamed from: e.t.a.f.g */
/* loaded from: classes2.dex */
public class CarDownLoadManager {

    /* renamed from: a */
    public volatile CarDownloadListEntity f17620a;

    /* compiled from: CarDownLoadManager.java */
    /* renamed from: e.t.a.f.g$b */
    /* loaded from: classes2.dex */
    public static class C4807b {

        /* renamed from: a */
        public static final CarDownLoadManager f17621a = new CarDownLoadManager();
    }

    /* renamed from: c */
    public static CarDownLoadManager m4420c() {
        return C4807b.f17621a;
    }

    /* renamed from: a */
    public void m4425a(CarDownloadEntity carDownloadEntity) {
    }

    /* renamed from: a */
    public final synchronized void m4424a(CarDownloadListEntity carDownloadListEntity) {
        if (carDownloadListEntity != null) {
            try {
                this.f17620a = carDownloadListEntity;
                C6014k.m1347b(GsonUtils.toJson(carDownloadListEntity), m4426a());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public File m4421b(String str) {
        return C6014k.m1341e(GiftConfig.INSTANCE.carAnimResRootPath + str);
    }

    /* renamed from: b */
    public void m4422b() {
    }

    public CarDownLoadManager() {
    }

    /* renamed from: c */
    public final void m4419c(String str) {
        if (this.f17620a != null && this.f17620a.carList != null && this.f17620a.carList.size() > 0) {
            CarDownloadListEntity carDownloadListEntity = this.f17620a;
            Iterator<CarDownloadEntity> it = carDownloadListEntity.carList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CarDownloadEntity next = it.next();
                if (next.f4631id.equals(str)) {
                    next.animLocalPath = "";
                    break;
                }
            }
            m4424a(carDownloadListEntity);
        }
    }

    /* renamed from: a */
    public CarDownloadEntity m4423a(String str) {
        CarDownloadEntity carDownloadEntity = null;
        if (!(this.f17620a == null || this.f17620a.carList == null || this.f17620a.carList.size() <= 0)) {
            for (CarDownloadEntity carDownloadEntity2 : this.f17620a.carList) {
                if (TextUtils.equals(carDownloadEntity2.f4631id, str) && !TextUtils.isEmpty(carDownloadEntity2.animLocalPath)) {
                    if (C6014k.m1338h(carDownloadEntity2.animLocalPath)) {
                        carDownloadEntity = carDownloadEntity2;
                    } else {
                        m4419c(str);
                    }
                }
            }
        }
        return carDownloadEntity;
    }

    /* renamed from: a */
    public final String m4426a() {
        return GiftConfig.INSTANCE.carAnimResRootPath + GiftConfig.INSTANCE.CAR_CONFIG_NAME;
    }
}
