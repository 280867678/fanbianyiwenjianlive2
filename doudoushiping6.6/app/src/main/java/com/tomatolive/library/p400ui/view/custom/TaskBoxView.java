package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.TaskBoxEntity;
import com.tomatolive.library.p400ui.view.task.TaskBoxUtils;
import com.tomatolive.library.p400ui.view.widget.badgeView.QBadgeView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.RxViewUtils;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tomatolive.library.ui.view.custom.TaskBoxView */
/* loaded from: classes5.dex */
public class TaskBoxView extends RelativeLayout {
    private RelativeLayout boxRoot;
    private AbstractC17789b disposable;
    private ImageView ivIcon;
    private OnRefreshTaskListener listener;
    private TextView mTaskCountdown;
    private TextView mTaskReceive;
    private QBadgeView qBadgeView;
    private AtomicInteger recieveCount;

    /* renamed from: com.tomatolive.library.ui.view.custom.TaskBoxView$OnRefreshTaskListener */
    /* loaded from: classes5.dex */
    public interface OnRefreshTaskListener {
        void onRefreshTask(TaskBoxEntity taskBoxEntity);

        void onShowDialog();

        void onTaskComplete(TaskBoxEntity taskBoxEntity);
    }

    public void setOnRefreshTaskListener(OnRefreshTaskListener onRefreshTaskListener) {
        this.listener = onRefreshTaskListener;
    }

    public TaskBoxView(Context context) {
        this(context, null);
    }

    public TaskBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TaskBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.recieveCount = new AtomicInteger(0);
        init(context);
    }

    private void init(Context context) {
        inflate(context, C14375R.C14379layout.fq_taskbox_layout, this);
        this.boxRoot = (RelativeLayout) findViewById(C14375R.C14378id.rl_task_root);
        this.ivIcon = (ImageView) findViewById(C14375R.C14378id.iv_taskbox);
        this.mTaskReceive = (TextView) findViewById(C14375R.C14378id.task_receive);
        this.mTaskCountdown = (TextView) findViewById(C14375R.C14378id.task_countdown);
        this.boxRoot.setVisibility(4);
        this.qBadgeView = new QBadgeView(context);
        this.qBadgeView.bindTarget(this.ivIcon).setBadgeTextColor(-1).setBadgePadding(1.0f, true).setBadgeGravity(8388661).setBadgeBackgroundColor(ContextCompat.getColor(getContext(), C14375R.color.fq_colorRed)).setBadgeTextSize(10.0f, true).stroke(-1, 1.0f, true);
        initListener();
    }

    private void initListener() {
        RxViewUtils.getInstance().throttleFirst(this.boxRoot, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$TaskBoxView$C2w7FTiFo10M-irwD5EXrInoxQI
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                TaskBoxView.this.lambda$initListener$0$TaskBoxView(obj);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$TaskBoxView(Object obj) {
        OnRefreshTaskListener onRefreshTaskListener = this.listener;
        if (onRefreshTaskListener != null) {
            onRefreshTaskListener.onShowDialog();
        }
    }

    public void changeRedCount(boolean z) {
        if (z) {
            this.recieveCount.getAndIncrement();
        } else {
            this.recieveCount.getAndDecrement();
        }
        refreshRedCount();
    }

    private void refreshRedCount() {
        if (this.recieveCount.get() > 0) {
            this.qBadgeView.setVisibility(0);
            this.qBadgeView.setBadgeNumber(this.recieveCount.get());
            return;
        }
        this.qBadgeView.setVisibility(8);
    }

    public void checkToCountdown() {
        AbstractC17789b bVar;
        TaskBoxEntity taskingEntity = getTaskingEntity(TaskBoxUtils.getInstance().getData());
        if (this.recieveCount.get() != 0) {
            if (taskingEntity != null && ((bVar = this.disposable) == null || bVar.isDisposed())) {
                startTaskCountdown(taskingEntity);
            }
            this.mTaskCountdown.setVisibility(8);
            this.mTaskReceive.setVisibility(0);
        } else if (taskingEntity != null) {
            AbstractC17789b bVar2 = this.disposable;
            if (bVar2 == null || bVar2.isDisposed()) {
                startTaskCountdown(taskingEntity);
            }
            this.mTaskCountdown.setVisibility(0);
            this.mTaskReceive.setVisibility(8);
        } else {
            this.mTaskCountdown.setVisibility(8);
            this.mTaskReceive.setVisibility(8);
        }
    }

    public void refreshTaskButton() {
        this.boxRoot.setVisibility(0);
        for (TaskBoxEntity taskBoxEntity : TaskBoxUtils.getInstance().getData()) {
            if (taskBoxEntity.getStatus() == 1) {
                this.recieveCount.getAndIncrement();
                this.mTaskCountdown.setText(getContext().getString(AppUtils.isConsumptionPermissionUser() ? C14375R.string.fq_receive_task : C14375R.string.fq_receive_task_box));
            }
            if (taskBoxEntity.getStatus() == 0) {
                String stringForTime = DateUtils.stringForTime(NumberUtils.string2long(taskBoxEntity.getOpenTime(), 1L) * 1000);
                TextView textView = this.mTaskCountdown;
                if (!AppUtils.isConsumptionPermissionUser()) {
                    stringForTime = getContext().getString(C14375R.string.fq_receive_task_box);
                }
                textView.setText(stringForTime);
            }
        }
        refreshRedCount();
        checkToCountdown();
    }

    @AbstractC0209ag
    private TaskBoxEntity getTaskingEntity(List<TaskBoxEntity> list) {
        for (TaskBoxEntity taskBoxEntity : list) {
            if (taskBoxEntity.getStatus() == 0) {
                return taskBoxEntity;
            }
        }
        return null;
    }

    private void startTaskCountdown(final TaskBoxEntity taskBoxEntity) {
        final String openTime = taskBoxEntity.getOpenTime();
        if (!TaskBoxUtils.getInstance().isPushInBackground()) {
            TaskBoxUtils.getInstance().setOpenTime(openTime);
        }
        AbstractC18590z.m15479a(1L, TimeUnit.SECONDS).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$TaskBoxView$v6zH5GNGbY547OmGXXmTuXB2c_0
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(NumberUtils.string2long(openTime) - ((Long) obj).longValue());
                return valueOf;
            }
        }).m15181f(Long.parseLong(openTime) + 1).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<Long>() { // from class: com.tomatolive.library.ui.view.custom.TaskBoxView.1
            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                TaskBoxView.this.disposable = bVar;
            }

            public void onNext(Long l) {
                String stringForTime = DateUtils.stringForTime(l.longValue() * 1000);
                TextView textView = TaskBoxView.this.mTaskCountdown;
                if (!AppUtils.isConsumptionPermissionUser()) {
                    stringForTime = TaskBoxView.this.getContext().getString(C14375R.string.fq_receive_task_box);
                }
                textView.setText(stringForTime);
                if (TaskBoxView.this.listener != null) {
                    taskBoxEntity.setOpenTime(String.valueOf(l));
                    TaskBoxView.this.listener.onRefreshTask(taskBoxEntity);
                }
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                TaskBoxView.this.disposable.dispose();
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                TaskBoxView.this.disposable.dispose();
                if (TaskBoxView.this.listener != null) {
                    TaskBoxView.this.listener.onTaskComplete(taskBoxEntity);
                }
            }
        });
    }

    public void release() {
        AbstractC17789b bVar = this.disposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.disposable.dispose();
            this.disposable = null;
        }
        AtomicInteger atomicInteger = this.recieveCount;
        if (atomicInteger != null) {
            atomicInteger.set(0);
        }
    }
}
