package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.room.q */
/* loaded from: classes.dex */
public class SQLiteCopyOpenHelperFactory implements SupportSQLiteOpenHelper.AbstractC0783c {
    @Nullable

    /* renamed from: a */
    private final String f8321a;
    @Nullable

    /* renamed from: b */
    private final File f8322b;
    @NonNull

    /* renamed from: c */
    private final SupportSQLiteOpenHelper.AbstractC0783c f8323c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SQLiteCopyOpenHelperFactory(@Nullable String str, @Nullable File file, @NonNull SupportSQLiteOpenHelper.AbstractC0783c cVar) {
        this.f8321a = str;
        this.f8322b = file;
        this.f8323c = cVar;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0783c
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo34853a(SupportSQLiteOpenHelper.C0781b bVar) {
        return new SQLiteCopyOpenHelper(bVar.f6895a, this.f8321a, this.f8322b, bVar.f6897c.f6894a, this.f8323c.mo34853a(bVar));
    }
}
