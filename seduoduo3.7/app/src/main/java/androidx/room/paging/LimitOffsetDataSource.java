package androidx.room.paging;

import androidx.annotation.NonNull;
import androidx.paging.PositionalDataSource;
import androidx.room.InvalidationTracker;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class LimitOffsetDataSource<T> extends PositionalDataSource<T> {

    /* renamed from: androidx.room.paging.LimitOffsetDataSource$1 */
    /* loaded from: classes.dex */
    public class C06021 extends InvalidationTracker.Observer {
        public final /* synthetic */ LimitOffsetDataSource this$0;

        @Override // androidx.room.InvalidationTracker.Observer
        /* renamed from: a */
        public void mo36830a(@NonNull Set<String> set) {
            this.this$0.invalidate();
        }
    }
}
