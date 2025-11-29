package e.t.a.h.f.g;

import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BoomStatusEntity;
import com.slzhibo.library.model.CheckTicketEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.LiveInitInfoEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.OnLineUsersEntity;
import com.slzhibo.library.model.PKRecordEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import e.t.a.e.b;
import java.util.List;

/* compiled from: ISLLiveView.java */
/* loaded from: classes2.dex */
public interface u0 extends b {
    void B();

    void G();

    void N();

    void V();

    void a();

    void a(int i2, String str);

    void a(long j);

    void a(BannerEntity bannerEntity);

    void a(BoomStatusEntity boomStatusEntity);

    void a(CheckTicketEntity checkTicketEntity);

    void a(GuardItemEntity guardItemEntity);

    void a(MyAccountEntity myAccountEntity);

    void a(OnLineUsersEntity onLineUsersEntity);

    void a(PropConfigEntity propConfigEntity);

    void a(TaskBoxEntity taskBoxEntity);

    void a(TrumpetStatusEntity trumpetStatusEntity);

    void a(WSAddressEntity wSAddressEntity);

    void a(String str, String str2, LiveInitInfoEntity liveInitInfoEntity, boolean z, boolean z2);

    void a(String str, List<BannerEntity> list);

    void a(boolean z, boolean z2, PKRecordEntity pKRecordEntity);

    void b();

    void b(PropConfigEntity propConfigEntity);

    void b(TaskBoxEntity taskBoxEntity);

    void c();

    void c(TaskBoxEntity taskBoxEntity);

    void c(UserEntity userEntity);

    void c(List<TaskBoxEntity> list, boolean z);

    void d(AnchorEntity anchorEntity);

    void d(String str);

    void d(List<GiftDownloadItemEntity> list);

    void e(int i2);

    void e(int i2, String str);

    void e(List<GiftBoxEntity> list);

    void h(int i2, String str);

    void i(List<QMInteractTaskEntity> list);

    void n();

    void u();

    void y();

    void z();
}
