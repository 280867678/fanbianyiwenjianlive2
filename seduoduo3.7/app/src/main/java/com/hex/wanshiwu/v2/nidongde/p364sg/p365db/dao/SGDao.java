package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.dao;

import androidx.room.Dao;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.QKSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.QKVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.SGSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.SGVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.XRKSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.XRKVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.YTBSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.YTBVideo;
import io.reactivex.Single;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: SGDao.kt */
@Dao
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao */
/* loaded from: classes2.dex */
public interface SGDao {
    @NotNull
    /* renamed from: a */
    Single<List<YTBSort>> mo11317a();

    @NotNull
    /* renamed from: a */
    Single<List<SGVideo>> mo11315a(@NotNull String str, int i, int i2);

    @NotNull
    /* renamed from: b */
    Single<List<XRKSort>> mo11314b();

    @NotNull
    /* renamed from: b */
    Single<List<YTBVideo>> mo11313b(@NotNull String str, int i, int i2);

    @NotNull
    /* renamed from: c */
    Single<List<QKSort>> mo11312c();

    @NotNull
    /* renamed from: c */
    Single<List<XRKVideo>> mo11311c(@NotNull String str, int i, int i2);

    @NotNull
    /* renamed from: d */
    Single<List<SGSort>> mo11310d();

    @NotNull
    /* renamed from: d */
    Single<List<QKVideo>> mo11309d(@NotNull String str, int i, int i2);
}
