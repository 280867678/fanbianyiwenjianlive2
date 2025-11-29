package e.t.a.f;

import android.text.TextUtils;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarDownloadListEntity;
import com.slzhibo.library.utils.GsonUtils;
import e.t.a.i.k;
import java.io.File;
import java.util.Iterator;

/* compiled from: CarDownLoadManager.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public volatile CarDownloadListEntity f11828a;

    /* compiled from: CarDownLoadManager.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final g f11829a = new g();
    }

    public static g c() {
        return b.f11829a;
    }

    public void a(CarDownloadEntity carDownloadEntity) {
    }

    public final synchronized void a(CarDownloadListEntity carDownloadListEntity) {
        if (carDownloadListEntity != null) {
            try {
                this.f11828a = carDownloadListEntity;
                k.b(GsonUtils.toJson(carDownloadListEntity), a());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public File b(String str) {
        return k.e(GiftConfig.INSTANCE.carAnimResRootPath + str);
    }

    public void b() {
    }

    public g() {
    }

    public final void c(String str) {
        if (this.f11828a != null && this.f11828a.carList != null && this.f11828a.carList.size() > 0) {
            CarDownloadListEntity carDownloadListEntity = this.f11828a;
            Iterator<CarDownloadEntity> it = carDownloadListEntity.carList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CarDownloadEntity next = it.next();
                if (next.id.equals(str)) {
                    next.animLocalPath = "";
                    break;
                }
            }
            a(carDownloadListEntity);
        }
    }

    public CarDownloadEntity a(String str) {
        CarDownloadEntity carDownloadEntity = null;
        if (!(this.f11828a == null || this.f11828a.carList == null || this.f11828a.carList.size() <= 0)) {
            for (CarDownloadEntity carDownloadEntity2 : this.f11828a.carList) {
                if (TextUtils.equals(carDownloadEntity2.id, str) && !TextUtils.isEmpty(carDownloadEntity2.animLocalPath)) {
                    if (k.h(carDownloadEntity2.animLocalPath)) {
                        carDownloadEntity = carDownloadEntity2;
                    } else {
                        c(str);
                    }
                }
            }
        }
        return carDownloadEntity;
    }

    public final String a() {
        return GiftConfig.INSTANCE.carAnimResRootPath + GiftConfig.INSTANCE.CAR_CONFIG_NAME;
    }
}
