package com.slzhibo.library.p095ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p002v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.p095ui.view.task.TaskBoxUtils;
import com.slzhibo.library.p095ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p114io.reactivex.Observable;
import p114io.reactivex.Observer;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Function;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.view.custom.TaskBoxView */
public class TaskBoxView extends RelativeLayout {
    private RelativeLayout boxRoot;
    private Disposable disposable;
    private OnRefreshTaskListener listener;
    private TextView mTaskCountdown;
    private TextView mTaskReceive;
    private QBadgeView qBadgeView;
    private AtomicInteger recieveCount;

    /* renamed from: com.slzhibo.library.ui.view.custom.TaskBoxView$OnRefreshTaskListener */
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
        RelativeLayout.inflate(context, R$layout.fq_taskbox_layout, this);
        this.boxRoot = (RelativeLayout) findViewById(R$id.rl_task_root);
        this.mTaskReceive = (TextView) findViewById(R$id.task_receive);
        this.mTaskCountdown = (TextView) findViewById(R$id.task_countdown);
        this.boxRoot.setVisibility(4);
        this.qBadgeView = new QBadgeView(context);
        this.qBadgeView.bindTarget(this.boxRoot).setBadgeTextColor(-1).setBadgePadding(1.0f, true).setBadgeGravity(8388661).setBadgeBackgroundColor(ContextCompat.getColor(getContext(), R$color.fq_colorRed)).setBadgeTextSize(8.0f, true).stroke(-1, 1.0f, true);
        initListener();
    }

    private void initListener() {
        RxViewUtils.getInstance().throttleFirst(this.boxRoot, 500, new RxViewUtils.RxViewAction() {
            /* class com.slzhibo.library.p095ui.view.custom.$$Lambda$TaskBoxView$Ckfr9zf9ndIkhUyiqtUJVfhWtbE */

            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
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
        Disposable disposable2;
        TaskBoxEntity taskingEntity = getTaskingEntity(TaskBoxUtils.getInstance().getData());
        if (this.recieveCount.get() != 0) {
            if (taskingEntity != null && ((disposable2 = this.disposable) == null || disposable2.isDisposed())) {
                startTaskCountdown(taskingEntity);
            }
            this.mTaskCountdown.setVisibility(8);
            this.mTaskReceive.setVisibility(0);
        } else if (taskingEntity != null) {
            Disposable disposable3 = this.disposable;
            if (disposable3 == null || disposable3.isDisposed()) {
                startTaskCountdown(taskingEntity);
            }
            this.mTaskCountdown.setVisibility(0);
            this.mTaskReceive.setVisibility(8);
        } else {
            this.mTaskCountdown.setVisibility(8);
            this.mTaskReceive.setVisibility(0);
        }
    }

    public void refreshTaskButton() {
        this.boxRoot.setVisibility(0);
        for (TaskBoxEntity taskBoxEntity : TaskBoxUtils.getInstance().getData()) {
            if (taskBoxEntity.getStatus() == 1) {
                this.recieveCount.getAndIncrement();
                this.mTaskCountdown.setText(getContext().getString(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_task : R$string.fq_receive_task_box));
            }
            if (taskBoxEntity.getStatus() == 0) {
                String stringForTime = DateUtils.stringForTime(NumberUtils.string2long(taskBoxEntity.getOpenTime(), 1) * 1000);
                TextView textView = this.mTaskCountdown;
                if (!AppUtils.isConsumptionPermissionUser()) {
                    stringForTime = getContext().getString(R$string.fq_receive_task_box);
                }
                textView.setText(stringForTime);
            }
        }
        refreshRedCount();
        checkToCountdown();
    }

    @Nullable
    private TaskBoxEntity getTaskingEntity(List<TaskBoxEntity> list) {
        for (TaskBoxEntity taskBoxEntity : list) {
            if (taskBoxEntity.getStatus() == 0) {
                return taskBoxEntity;
            }
        }
        return null;
    }

    private void startTaskCountdown(final TaskBoxEntity taskBoxEntity) {
        String openTime = taskBoxEntity.getOpenTime();
        if (!TaskBoxUtils.getInstance().isPushInBackground()) {
            TaskBoxUtils.getInstance().setOpenTime(openTime);
        }
        Observable.interval(1, TimeUnit.SECONDS).map(new Function(openTime) {
            /* class com.slzhibo.library.p095ui.view.custom.$$Lambda$TaskBoxView$OFfq6qfD1YpyafnVcYDCCzN9bK8 */
            private final /* synthetic */ String f$0;

            {
                this.f$0 = r1;
            }

            @Override // p114io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return Long.valueOf(NumberUtils.string2long(this.f$0) - ((Long) obj).longValue());
            }
        }).take(Long.parseLong(openTime) + 1).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() {
            /* class com.slzhibo.library.p095ui.view.custom.TaskBoxView.C36011 */

            @Override // p114io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                TaskBoxView.this.disposable = disposable;
            }

            public void onNext(Long l) {
                String stringForTime = DateUtils.stringForTime(l.longValue() * 1000);
                TextView textView = TaskBoxView.this.mTaskCountdown;
                if (!AppUtils.isConsumptionPermissionUser()) {
                    stringForTime = TaskBoxView.this.getContext().getString(R$string.fq_receive_task_box);
                }
                textView.setText(stringForTime);
                if (TaskBoxView.this.listener != null) {
                    taskBoxEntity.setOpenTime(String.valueOf(l));
                    TaskBoxView.this.listener.onRefreshTask(taskBoxEntity);
                }
            }

            @Override // p114io.reactivex.Observer
            public void onError(Throwable th) {
                TaskBoxView.this.disposable.dispose();
            }

            @Override // p114io.reactivex.Observer
            public void onComplete() {
                TaskBoxView.this.disposable.dispose();
                if (TaskBoxView.this.listener != null) {
                    TaskBoxView.this.listener.onTaskComplete(taskBoxEntity);
                }
            }
        });
    }

    public void release() {
        Disposable disposable2 = this.disposable;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.disposable.dispose();
            this.disposable = null;
        }
        AtomicInteger atomicInteger = this.recieveCount;
        if (atomicInteger != null) {
            atomicInteger.set(0);
        }
    }
}
