package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.p018ui.view.custom.TaskBoxView;
import com.slzhibo.library.p018ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p304t.p305a.p316h.p328f.p351j.TaskBoxUtils;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.TaskBoxView */
/* loaded from: classes2.dex */
public class TaskBoxView extends RelativeLayout {

    /* renamed from: b */
    public RelativeLayout f6398b;

    /* renamed from: c */
    public TextView f6399c;

    /* renamed from: d */
    public TextView f6400d;

    /* renamed from: e */
    public QBadgeView f6401e;

    /* renamed from: f */
    public AtomicInteger f6402f;

    /* renamed from: g */
    public Disposable f6403g;

    /* renamed from: h */
    public AbstractC2385b f6404h;

    /* renamed from: com.slzhibo.library.ui.view.custom.TaskBoxView$a */
    /* loaded from: classes2.dex */
    public class C2384a implements Observer<Long> {

        /* renamed from: b */
        public final /* synthetic */ TaskBoxEntity f6405b;

        public C2384a(TaskBoxEntity taskBoxEntity) {
            this.f6405b = taskBoxEntity;
        }

        /* renamed from: a */
        public void onNext(Long l) {
            String f = C5991i.m1473f(l.longValue() * 1000);
            TextView textView = TaskBoxView.this.f6400d;
            if (!AppUtils.isConsumptionPermissionUser()) {
                f = TaskBoxView.this.getContext().getString(R$string.fq_receive_task_box);
            }
            textView.setText(f);
            if (TaskBoxView.this.f6404h != null) {
                this.f6405b.setOpenTime(String.valueOf(l));
                TaskBoxView.this.f6404h.mo16083b(this.f6405b);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            TaskBoxView.this.f6403g.dispose();
            if (TaskBoxView.this.f6404h != null) {
                TaskBoxView.this.f6404h.mo16084a(this.f6405b);
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            TaskBoxView.this.f6403g.dispose();
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            TaskBoxView.this.f6403g = bVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.TaskBoxView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2385b {
        /* renamed from: a */
        void mo16085a();

        /* renamed from: a */
        void mo16084a(TaskBoxEntity taskBoxEntity);

        /* renamed from: b */
        void mo16083b(TaskBoxEntity taskBoxEntity);
    }

    public TaskBoxView(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m16088d() {
        this.f6398b.setVisibility(0);
        for (TaskBoxEntity taskBoxEntity : TaskBoxUtils.m2842e().m2844c()) {
            if (taskBoxEntity.getStatus() == 1) {
                this.f6402f.getAndIncrement();
                this.f6400d.setText(getContext().getString(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_task : R$string.fq_receive_task_box));
            }
            if (taskBoxEntity.getStatus() == 0) {
                String f = C5991i.m1473f(NumberUtils.string2long(taskBoxEntity.getOpenTime(), 1L) * 1000);
                TextView textView = this.f6400d;
                if (!AppUtils.isConsumptionPermissionUser()) {
                    f = getContext().getString(R$string.fq_receive_task_box);
                }
                textView.setText(f);
            }
        }
        m16090c();
        m16101a();
    }

    /* renamed from: e */
    public void m16087e() {
        Disposable bVar = this.f6403g;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6403g.dispose();
            this.f6403g = null;
        }
        AtomicInteger atomicInteger = this.f6402f;
        if (atomicInteger != null) {
            atomicInteger.set(0);
        }
    }

    public void setOnRefreshTaskListener(AbstractC2385b bVar) {
        this.f6404h = bVar;
    }

    public TaskBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m16092b() {
        RxViewUtils.m1121a().m1120a(this.f6398b, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.b1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                TaskBoxView.this.m16096a(obj);
            }
        });
    }

    /* renamed from: c */
    public final void m16090c() {
        if (this.f6402f.get() > 0) {
            this.f6401e.setVisibility(0);
            this.f6401e.m14227d(this.f6402f.get());
            return;
        }
        this.f6401e.setVisibility(8);
    }

    public TaskBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6402f = new AtomicInteger(0);
        m16100a(context);
    }

    /* renamed from: a */
    public final void m16100a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_taskbox_layout, this);
        this.f6398b = (RelativeLayout) findViewById(R$id.rl_task_root);
        this.f6399c = (TextView) findViewById(R$id.task_receive);
        this.f6400d = (TextView) findViewById(R$id.task_countdown);
        this.f6398b.setVisibility(4);
        this.f6401e = new QBadgeView(context);
        this.f6401e.m14235a(this.f6398b).mo2723a(-1).mo2724a(1.0f, true).mo2719b(8388661).mo2718c(ContextCompat.getColor(getContext(), R$color.fq_colorRed)).mo2720b(8.0f, true).mo2722a(-1, 1.0f, true);
        m16092b();
    }

    /* renamed from: a */
    public /* synthetic */ void m16096a(Object obj) {
        AbstractC2385b bVar = this.f6404h;
        if (bVar != null) {
            bVar.mo16085a();
        }
    }

    /* renamed from: a */
    public void m16093a(boolean z) {
        if (z) {
            this.f6402f.getAndIncrement();
        } else {
            this.f6402f.getAndDecrement();
        }
        m16090c();
    }

    /* renamed from: a */
    public void m16101a() {
        Disposable bVar;
        TaskBoxEntity a = m16094a(TaskBoxUtils.m2842e().m2844c());
        if (this.f6402f.get() != 0) {
            if (a != null && ((bVar = this.f6403g) == null || bVar.isDisposed())) {
                m16099a(a);
            }
            this.f6400d.setVisibility(8);
            this.f6399c.setVisibility(0);
        } else if (a != null) {
            Disposable bVar2 = this.f6403g;
            if (bVar2 == null || bVar2.isDisposed()) {
                m16099a(a);
            }
            this.f6400d.setVisibility(0);
            this.f6399c.setVisibility(8);
        } else {
            this.f6400d.setVisibility(8);
            this.f6399c.setVisibility(0);
        }
    }

    @Nullable
    /* renamed from: a */
    public final TaskBoxEntity m16094a(List<TaskBoxEntity> list) {
        for (TaskBoxEntity taskBoxEntity : list) {
            if (taskBoxEntity.getStatus() == 0) {
                return taskBoxEntity;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m16099a(TaskBoxEntity taskBoxEntity) {
        final String openTime = taskBoxEntity.getOpenTime();
        if (!TaskBoxUtils.m2842e().m2843d()) {
            TaskBoxUtils.m2842e().m2848a(openTime);
        }
        Observable.m480d(1L, TimeUnit.SECONDS).m484c(new Function() { // from class: e.t.a.h.f.a.c1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(NumberUtils.string2long(openTime) - ((Long) obj).longValue());
                return valueOf;
            }
        }).m481d(Long.parseLong(openTime) + 1).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2384a(taskBoxEntity));
    }
}
