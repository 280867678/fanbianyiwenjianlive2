package androidx.room;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class RxRoom {

    /* renamed from: a */
    public static final Object f5698a = new Object();

    /* renamed from: androidx.room.RxRoom$1 */
    /* loaded from: classes.dex */
    public class C05911 implements FlowableOnSubscribe<Object> {

        /* renamed from: a */
        public final /* synthetic */ String[] f5699a;

        /* renamed from: b */
        public final /* synthetic */ RoomDatabase f5700b;

        @Override // io.reactivex.FlowableOnSubscribe
        /* renamed from: a */
        public void mo5727a(final FlowableEmitter<Object> flowableEmitter) throws Exception {
            final InvalidationTracker.Observer observer = new InvalidationTracker.Observer(this.f5699a) { // from class: androidx.room.RxRoom.1.1
                @Override // androidx.room.InvalidationTracker.Observer
                /* renamed from: a */
                public void mo36830a(@NonNull Set<String> set) {
                    if (!flowableEmitter.isCancelled()) {
                        flowableEmitter.mo5088a((FlowableEmitter) RxRoom.f5698a);
                    }
                }
            };
            if (!flowableEmitter.isCancelled()) {
                this.f5700b.m36873e().m36922a(observer);
                flowableEmitter.mo5478a(Disposables.m5641a(new Action() { // from class: androidx.room.RxRoom.1.2
                    @Override // io.reactivex.functions.Action
                    public void run() throws Exception {
                        C05911.this.f5700b.m36873e().m36911c(observer);
                    }
                }));
            }
            if (!flowableEmitter.isCancelled()) {
                flowableEmitter.mo5088a((FlowableEmitter<Object>) RxRoom.f5698a);
            }
        }
    }

    /* renamed from: androidx.room.RxRoom$2 */
    /* loaded from: classes.dex */
    public class C05942 implements Function<Object, MaybeSource<T>> {

        /* renamed from: a */
        public final /* synthetic */ Maybe f5703a;

        @Override // io.reactivex.functions.Function
        public MaybeSource<T> apply(Object obj) throws Exception {
            return this.f5703a;
        }
    }

    /* renamed from: androidx.room.RxRoom$3 */
    /* loaded from: classes.dex */
    public class C05953 implements ObservableOnSubscribe<Object> {

        /* renamed from: a */
        public final /* synthetic */ String[] f5704a;

        /* renamed from: b */
        public final /* synthetic */ RoomDatabase f5705b;

        @Override // io.reactivex.ObservableOnSubscribe
        /* renamed from: a */
        public void mo5674a(final ObservableEmitter<Object> observableEmitter) throws Exception {
            final InvalidationTracker.Observer observer = new InvalidationTracker.Observer(this.f5704a) { // from class: androidx.room.RxRoom.3.1
                @Override // androidx.room.InvalidationTracker.Observer
                /* renamed from: a */
                public void mo36830a(@NonNull Set<String> set) {
                    observableEmitter.mo5088a((ObservableEmitter) RxRoom.f5698a);
                }
            };
            this.f5705b.m36873e().m36922a(observer);
            observableEmitter.mo5089a(Disposables.m5641a(new Action() { // from class: androidx.room.RxRoom.3.2
                @Override // io.reactivex.functions.Action
                public void run() throws Exception {
                    C05953.this.f5705b.m36873e().m36911c(observer);
                }
            }));
            observableEmitter.mo5088a((ObservableEmitter<Object>) RxRoom.f5698a);
        }
    }

    /* renamed from: androidx.room.RxRoom$4 */
    /* loaded from: classes.dex */
    public class C05984 implements Function<Object, MaybeSource<T>> {

        /* renamed from: a */
        public final /* synthetic */ Maybe f5708a;

        @Override // io.reactivex.functions.Function
        public MaybeSource<T> apply(Object obj) throws Exception {
            return this.f5708a;
        }
    }

    /* renamed from: a */
    public static <T> Single<T> m36839a(final Callable<T> callable) {
        return Single.m5669a(new SingleOnSubscribe<T>() { // from class: androidx.room.RxRoom.5
            @Override // io.reactivex.SingleOnSubscribe
            /* renamed from: a */
            public void mo5657a(SingleEmitter<T> singleEmitter) throws Exception {
                try {
                    singleEmitter.mo4838c(callable.call());
                } catch (EmptyResultSetException e) {
                    singleEmitter.mo4840a(e);
                }
            }
        });
    }
}
