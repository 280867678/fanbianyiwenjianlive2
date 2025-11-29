package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.ui.adapter.QMInteractTaskAdapter;
import com.slzhibo.library.ui.adapter.QMTagAdapter;
import com.slzhibo.library.ui.adapter.QMTaskTagAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.download.GiftDownLoadManager;
import p067e.slzhibo.library.utils.C5970b0;
import p067e.slzhibo.library.utils.EmojiFilter;
import p067e.slzhibo.library.utils.SoftKeyboardUtils;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog */
/* loaded from: classes2.dex */
public class QMInteractDialog extends BaseBottomDialogFragment {

    /* renamed from: A */
    public RecyclerView f7202A;

    /* renamed from: B */
    public EditText f7203B;

    /* renamed from: C */
    public ImageView f7204C;

    /* renamed from: D */
    public TextView f7205D;

    /* renamed from: E */
    public EditText f7206E;

    /* renamed from: F */
    public TextView f7207F;

    /* renamed from: G */
    public View f7208G;

    /* renamed from: H */
    public ImageView f7209H;

    /* renamed from: I */
    public QMInteractTaskAdapter f7210I;

    /* renamed from: J */
    public QMTagAdapter f7211J;

    /* renamed from: K */
    public HdGiftSelectAdapter f7212K;

    /* renamed from: L */
    public QMTaskListEmptyView f7213L;

    /* renamed from: M */
    public QMTaskTagAdapter f7214M;

    /* renamed from: N */
    public String f7215N;

    /* renamed from: O */
    public String f7216O;

    /* renamed from: Q */
    public String f7218Q;

    /* renamed from: R */
    public String f7219R;

    /* renamed from: U */
    public QMInteractTaskEntity f7222U;

    /* renamed from: g */
    public ImageView f7225g;

    /* renamed from: h */
    public FrameLayout f7226h;

    /* renamed from: i */
    public LinearLayout f7227i;

    /* renamed from: j */
    public TextView f7228j;

    /* renamed from: k */
    public TextView f7229k;

    /* renamed from: l */
    public RelativeLayout f7230l;

    /* renamed from: m */
    public RecyclerView f7231m;

    /* renamed from: n */
    public LinearLayout f7232n;

    /* renamed from: o */
    public LinearLayout f7233o;

    /* renamed from: p */
    public TextView f7234p;

    /* renamed from: q */
    public LinearLayout f7235q;

    /* renamed from: r */
    public EditText f7236r;

    /* renamed from: s */
    public RecyclerView f7237s;

    /* renamed from: t */
    public TextView f7238t;

    /* renamed from: u */
    public EditText f7239u;

    /* renamed from: v */
    public TextView f7240v;

    /* renamed from: w */
    public RecyclerView f7241w;

    /* renamed from: x */
    public LinearLayout f7242x;

    /* renamed from: y */
    public TextView f7243y;

    /* renamed from: z */
    public TextView f7244z;

    /* renamed from: f */
    public int f7224f = 1;

    /* renamed from: P */
    public String f7217P = "";

    /* renamed from: S */
    public String f7220S = "6";

    /* renamed from: T */
    public List<String> f7221T = new ArrayList();

    /* renamed from: V */
    public int f7223V = -1;

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$a */
    /* loaded from: classes2.dex */
    public class C2621a implements BaseQuickAdapter.OnItemChildClickListener {
        public C2621a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null) {
                int id = view.getId();
                if (id == R$id.iv_more) {
                    qMInteractTaskEntity.isEdit = true;
                    baseQuickAdapter.setData(i, qMInteractTaskEntity);
                } else if (id == R$id.iv_edit) {
                    qMInteractTaskEntity.isEdit = false;
                    baseQuickAdapter.setData(i, qMInteractTaskEntity);
                    QMInteractDialog.this.f7223V = i;
                    QMInteractDialog.this.m15165b(4);
                    QMInteractDialog.this.m15174a(qMInteractTaskEntity);
                } else if (id == R$id.iv_check) {
                    qMInteractTaskEntity.isSelected = !qMInteractTaskEntity.isSelected;
                    baseQuickAdapter.setData(i, qMInteractTaskEntity);
                } else if (id == R$id.iv_delete) {
                    qMInteractTaskEntity.isEdit = false;
                    baseQuickAdapter.setData(i, qMInteractTaskEntity);
                    QMInteractDialog.this.m15159b(qMInteractTaskEntity.taskId, i);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$a0 */
    /* loaded from: classes2.dex */
    public class C2622a0 extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public C2622a0(Context context) {
            super(context);
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            if (list != null) {
                QMInteractDialog.this.f7212K.setNewData(list);
                QMInteractDialog.this.f7212K.m17011a(-1);
                QMInteractDialog.this.f7216O = "";
                QMInteractDialog.this.f7215N = "";
                QMInteractDialog.this.f7238t.setText("");
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$b */
    /* loaded from: classes2.dex */
    public class C2623b implements BaseQuickAdapter.OnItemClickListener {
        public C2623b(QMInteractDialog qMInteractDialog) {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null) {
                qMInteractTaskEntity.isSelected = !qMInteractTaskEntity.isSelected;
                baseQuickAdapter.setData(i, qMInteractTaskEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$b0 */
    /* loaded from: classes2.dex */
    public class C2624b0 extends HttpResultFunction<List<GiftDownloadItemEntity>> {
        public C2624b0(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$c */
    /* loaded from: classes2.dex */
    public class C2625c implements BaseQuickAdapter.OnItemClickListener {
        public C2625c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null) {
                QMInteractDialog.this.f7211J.m16926a(i);
                QMInteractDialog.this.m15166a(qMInteractTaskEntity.taskName);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$c0 */
    /* loaded from: classes2.dex */
    public class C2626c0 implements Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>> {
        public C2626c0() {
        }

        /* renamed from: a */
        public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            GiftDownLoadManager.m4388g().m4399b(list);
            return Observable.m503a(QMInteractDialog.this.m15146f(list));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2627d implements View.OnClickListener {
        public View$OnClickListenerC2627d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.m15166a((String) null);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$d0 */
    /* loaded from: classes2.dex */
    public class C2628d0 extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public C2628d0(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2629e implements View.OnClickListener {
        public View$OnClickListenerC2629e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QMInteractDialog.this.f7214M.m16915a()) {
                QMInteractDialog.this.f7244z.setText(R$string.fq_qm_edit);
                QMInteractDialog.this.f7214M.m16913a(false);
                QMInteractDialog.this.m15178O();
                return;
            }
            QMInteractDialog.this.f7244z.setText(R$string.fq_qm_done);
            QMInteractDialog.this.f7214M.m16913a(true);
            if (QMInteractDialog.this.f7221T != null) {
                QMInteractDialog.this.f7221T.clear();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$e0 */
    /* loaded from: classes2.dex */
    public class C2630e0 implements Consumer<List<GiftDownloadItemEntity>> {
        public C2630e0() {
        }

        /* renamed from: a */
        public void accept(List<GiftDownloadItemEntity> list) throws Exception {
            if (list != null) {
                QMInteractDialog.this.f7212K.setNewData(list);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$f */
    /* loaded from: classes2.dex */
    public class C2631f implements BaseQuickAdapter.OnItemChildClickListener {
        public C2631f() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null && view.getId() == R$id.iv_task_delete) {
                QMInteractDialog.this.f7221T.add(qMInteractTaskEntity.taskId);
                baseQuickAdapter.remove(i);
                QMInteractDialog.this.m15177P();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$f0 */
    /* loaded from: classes2.dex */
    public class C2632f0 implements Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>> {
        public C2632f0() {
        }

        /* renamed from: a */
        public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            return Observable.m503a(QMInteractDialog.this.m15158b(list));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2633g implements View.OnClickListener {
        public View$OnClickListenerC2633g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.m15179L();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$g0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2634g0 implements View.OnClickListener {
        public View$OnClickListenerC2634g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.m15175a(7);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$h */
    /* loaded from: classes2.dex */
    public class View$OnFocusChangeListenerC2635h implements View.OnFocusChangeListener {
        public View$OnFocusChangeListenerC2635h() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (!z) {
                QMInteractDialog.this.m15181I();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$h0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2636h0 implements View.OnClickListener {
        public View$OnClickListenerC2636h0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.m15175a(8);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$i */
    /* loaded from: classes2.dex */
    public class C2637i extends SimpleRxObserver<List<QMInteractTaskEntity>> {
        public C2637i(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }

        public void accept(List<QMInteractTaskEntity> list) {
            QMInteractDialog.this.f7210I.setNewData(list);
            QMInteractDialog.this.f7232n.setVisibility(QMInteractDialog.this.f7210I.getData().isEmpty() ? 4 : 0);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$i0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2638i0 implements View.OnClickListener {
        public View$OnClickListenerC2638i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            List r = QMInteractDialog.this.m15133r();
            if (r.isEmpty()) {
                QMInteractDialog.this.showToast(R$string.fq_qm_interact_task_empty_tips);
            } else if (r.size() > 3) {
                QMInteractDialog.this.showToast(R$string.fq_qm_interact_task_max_tips);
            } else {
                QMInteractDialog.this.m15182H();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$j */
    /* loaded from: classes2.dex */
    public class C2639j extends ServerResultFunction<List<QMInteractTaskEntity>> {
        public C2639j(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$j0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2640j0 implements View.OnClickListener {
        public View$OnClickListenerC2640j0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SoftKeyboardUtils.m1631a(QMInteractDialog.this.getDialog());
            if (QMInteractDialog.this.f7241w.getVisibility() == 0) {
                QMInteractDialog.this.f7234p.setText(QMInteractDialog.this.f7224f == 4 ? R$string.fq_qm_edit_interact_task : R$string.fq_qm_add_interact_task);
                QMInteractDialog.this.f7235q.setVisibility(0);
                QMInteractDialog.this.f7241w.setVisibility(4);
                return;
            }
            QMInteractDialog.this.m15165b(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2641k implements View.OnClickListener {
        public View$OnClickListenerC2641k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.m15165b(3);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$k0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2642k0 implements View.OnClickListener {
        public View$OnClickListenerC2642k0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.f7234p.setText(R$string.fq_qm_add_gift_title);
            QMInteractDialog.this.f7235q.setVisibility(4);
            QMInteractDialog.this.f7241w.setVisibility(0);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$l */
    /* loaded from: classes2.dex */
    public class C2643l extends SimpleRxObserver<QMInteractTaskEntity> {

        /* renamed from: b */
        public final /* synthetic */ String f7263b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2643l(Context context, String str) {
            super(context);
            this.f7263b = str;
        }

        /* renamed from: a */
        public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
            SoftKeyboardUtils.m1631a(QMInteractDialog.this.getDialog());
            QMInteractDialog.this.m15165b(1);
            if (TextUtils.isEmpty(this.f7263b)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_add_interact_task_success);
                if (qMInteractTaskEntity != null) {
                    QMInteractDialog.this.f7232n.setVisibility(0);
                    QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                    qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                    qMInteractTaskEntity2.giftNum = QMInteractDialog.this.f7217P;
                    qMInteractTaskEntity2.giftMarkId = QMInteractDialog.this.f7215N;
                    qMInteractTaskEntity2.taskName = QMInteractDialog.this.f7218Q;
                    qMInteractTaskEntity2.giftUrl = QMInteractDialog.this.f7216O;
                    QMInteractDialog.this.f7210I.addData(0, (int) qMInteractTaskEntity2);
                    return;
                }
                QMInteractDialog.this.m15185F();
                return;
            }
            QMInteractDialog.this.showToast(R$string.fq_qm_edit_interact_task_success);
            if (QMInteractDialog.this.f7222U != null) {
                QMInteractDialog.this.f7222U.giftNum = QMInteractDialog.this.f7217P;
                QMInteractDialog.this.f7222U.giftMarkId = QMInteractDialog.this.f7215N;
                QMInteractDialog.this.f7222U.taskName = QMInteractDialog.this.f7218Q;
                QMInteractDialog.this.f7222U.giftUrl = QMInteractDialog.this.f7216O;
                if (QMInteractDialog.this.f7223V >= 0) {
                    QMInteractDialog.this.f7210I.setData(QMInteractDialog.this.f7223V, QMInteractDialog.this.f7222U);
                    return;
                }
                return;
            }
            QMInteractDialog.this.m15185F();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$l0 */
    /* loaded from: classes2.dex */
    public class C2644l0 implements BaseQuickAdapter.OnItemClickListener {
        public C2644l0() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
            if (giftDownloadItemEntity != null) {
                QMInteractDialog.this.f7212K.m17011a(i);
                QMInteractDialog.this.f7216O = giftDownloadItemEntity.imgurl;
                QMInteractDialog.this.f7215N = giftDownloadItemEntity.markId;
                QMInteractDialog.this.f7238t.setText(QMInteractDialog.this.f7212K.m17010a(giftDownloadItemEntity));
                QMInteractDialog.this.f7234p.setText(QMInteractDialog.this.f7224f == 4 ? R$string.fq_qm_edit_interact_task : R$string.fq_qm_add_interact_task);
                QMInteractDialog.this.f7235q.setVisibility(0);
                QMInteractDialog.this.f7241w.setVisibility(4);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$m */
    /* loaded from: classes2.dex */
    public class C2645m extends ServerResultFunction<QMInteractTaskEntity> {
        public C2645m(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$m0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2646m0 implements View.OnClickListener {
        public View$OnClickListenerC2646m0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog qMInteractDialog = QMInteractDialog.this;
            qMInteractDialog.f7218Q = qMInteractDialog.f7236r.getText().toString().trim();
            QMInteractDialog qMInteractDialog2 = QMInteractDialog.this;
            qMInteractDialog2.f7217P = qMInteractDialog2.f7239u.getText().toString().trim();
            if (TextUtils.isEmpty(QMInteractDialog.this.f7218Q) || QMInteractDialog.this.f7218Q.length() < 2 || QMInteractDialog.this.f7218Q.length() > 10) {
                QMInteractDialog.this.showToast(R$string.fq_qm_task_input_tips);
            } else if (EmojiFilter.m1470a(QMInteractDialog.this.f7218Q)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_input_emoji_tips);
            } else if (TextUtils.isEmpty(QMInteractDialog.this.f7215N)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_select_gift_tips);
            } else if (TextUtils.isEmpty(QMInteractDialog.this.f7217P)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_input_gift_num_tips);
            } else if (NumberUtils.string2long(QMInteractDialog.this.f7217P) > 9999) {
                QMInteractDialog.this.showToast(R$string.fq_qm_count_empty_tips);
            } else {
                QMInteractDialog qMInteractDialog3 = QMInteractDialog.this;
                qMInteractDialog3.m15149e(qMInteractDialog3.f7219R);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$n */
    /* loaded from: classes2.dex */
    public class C2647n extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ int f7267b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2647n(Context context, int i) {
            super(context);
            this.f7267b = i;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.showToast(R$string.fq_qm_task_delete_success_tips);
            QMInteractDialog.this.dismissLoadingDialog();
            QMInteractDialog.this.f7210I.remove(this.f7267b);
            QMInteractDialog.this.f7232n.setVisibility(QMInteractDialog.this.f7210I.getData().isEmpty() ? 4 : 0);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            QMInteractDialog.this.dismissLoadingDialog();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            QMInteractDialog.this.showLoadingDialog(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$o */
    /* loaded from: classes2.dex */
    public class C2648o extends ServerResultFunction<Object> {
        public C2648o(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$p */
    /* loaded from: classes2.dex */
    public class C2649p extends SimpleRxObserver<Object> {
        public C2649p(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.showToast(R$string.fq_qm_interact_task_publish_success);
            QMInteractDialog.this.m15189D();
            QMInteractDialog.this.dismiss();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE)) {
                QMInteractDialog.this.dismiss();
                QMInteractDialog.this.m15152d(true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$q */
    /* loaded from: classes2.dex */
    public class C2650q extends ServerResultFunction<Object> {
        public C2650q(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$r */
    /* loaded from: classes2.dex */
    public class C2651r extends SimpleRxObserver<QMInteractTaskConfigEntity> {
        public C2651r(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
            List<QMInteractTaskEntity> list;
            if (qMInteractTaskConfigEntity != null && (list = qMInteractTaskConfigEntity.intimateTaskAnchorList) != null) {
                QMInteractDialog.this.f7220S = qMInteractTaskConfigEntity.threshold;
                QMInteractDialog.this.f7206E.setText(QMInteractDialog.this.f7220S);
                QMInteractDialog.this.f7206E.setHint(QMInteractDialog.this.f7220S);
                QMInteractDialog.this.f7214M.setNewData(list);
                QMInteractDialog.this.f7211J.setNewData(list);
                QMInteractDialog.this.m15177P();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$s */
    /* loaded from: classes2.dex */
    public class C2652s extends ServerResultFunction<QMInteractTaskConfigEntity> {
        public C2652s(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$t */
    /* loaded from: classes2.dex */
    public class C2653t extends SimpleRxObserver<QMInteractTaskEntity> {

        /* renamed from: b */
        public final /* synthetic */ String f7271b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2653t(Context context, String str) {
            super(context);
            this.f7271b = str;
        }

        /* renamed from: a */
        public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
            if (qMInteractTaskEntity != null) {
                SoftKeyboardUtils.m1631a(QMInteractDialog.this.getDialog());
                QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                qMInteractTaskEntity2.taskName = this.f7271b;
                QMInteractDialog.this.f7214M.addData(0, (int) qMInteractTaskEntity2);
                QMInteractDialog.this.f7203B.setText("");
                QMInteractDialog.this.m15177P();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$u */
    /* loaded from: classes2.dex */
    public class C2654u extends ServerResultFunction<QMInteractTaskEntity> {
        public C2654u(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$v */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2655v implements View.OnClickListener {
        public View$OnClickListenerC2655v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.m15165b(3);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$w */
    /* loaded from: classes2.dex */
    public class C2656w extends SimpleRxObserver<Object> {
        public C2656w(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.m15176T();
            if (QMInteractDialog.this.f7221T != null) {
                QMInteractDialog.this.f7221T.clear();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$x */
    /* loaded from: classes2.dex */
    public class C2657x extends ServerResultFunction<Object> {
        public C2657x(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$y */
    /* loaded from: classes2.dex */
    public class C2658y extends SimpleRxObserver<Object> {
        public C2658y(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.showToast(R$string.fq_qm_lowest_gift_price_set_success);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            QMInteractDialog.this.showToast(R$string.fq_qm_lowest_gift_price_set_fail);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractDialog$z */
    /* loaded from: classes2.dex */
    public class C2659z extends ServerResultFunction<Object> {
        public C2659z(QMInteractDialog qMInteractDialog) {
        }
    }

    /* renamed from: H */
    public final void m15182H() {
        ApiRetrofit.getInstance().getApiService().chargeTaskPublishService(new RequestParams().getTaskIdParams(m15130t())).m484c(new C2650q(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2649p(this.mContext));
    }

    /* renamed from: I */
    public final void m15181I() {
        String trim = this.f7206E.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            ApiRetrofit.getInstance().getApiService().configGiftThresholdService(new RequestParams().getConfigGiftThresholdParams(trim)).m484c(new C2659z(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2658y(this.mContext));
        }
    }

    /* renamed from: J */
    public final void m15180J() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(UserInfoManager.getInstance().getUserId())).m484c(new C2652s(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2651r(this.mContext));
    }

    /* renamed from: L */
    public final void m15179L() {
        if (this.f7214M.getData().size() >= 9) {
            showToast(R$string.fq_qm_custom_task_max_add);
            return;
        }
        String trim = this.f7203B.getText().toString().trim();
        if (TextUtils.isEmpty(trim) || trim.length() < 2 || trim.length() > 6) {
            showToast(R$string.fq_qm_custom_task_max_word_hint);
        } else if (EmojiFilter.m1470a(trim)) {
            showToast(R$string.fq_qm_input_emoji_tips);
        } else if (m15160b(trim)) {
            showToast(R$string.fq_qm_custom_repeat_task_tips);
        } else {
            ApiRetrofit.getInstance().getApiService().taskConfigAddService(new RequestParams().getTaskNameTagParams(trim)).m484c(new C2654u(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2653t(this.mContext, trim));
        }
    }

    /* renamed from: O */
    public final void m15178O() {
        List<String> list = this.f7221T;
        if (list != null && !list.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().taskConfigDelService(new RequestParams().getTaskTagDelParams(this.f7221T)).m484c(new C2657x(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2656w(this.mContext));
        }
    }

    /* renamed from: P */
    public final void m15177P() {
        int i = 0;
        this.f7202A.setVisibility(!this.f7214M.getData().isEmpty() ? 0 : 4);
        View view = this.f7208G;
        if (!this.f7214M.getData().isEmpty()) {
            i = 4;
        }
        view.setVisibility(i);
    }

    /* renamed from: T */
    public final void m15176T() {
        List<QMInteractTaskEntity> data = this.f7211J.getData();
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            for (String str : this.f7221T) {
                if (TextUtils.equals(qMInteractTaskEntity.taskId, str)) {
                    data.remove(qMInteractTaskEntity);
                }
            }
        }
        this.f7211J.setNewData(data);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_interact;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7213L.setTaskAddListener(new View$OnClickListenerC2641k());
        view.findViewById(R$id.tv_add_new_task).setOnClickListener(new View$OnClickListenerC2655v());
        this.f7228j.setOnClickListener(new View$OnClickListenerC2634g0());
        this.f7229k.setOnClickListener(new View$OnClickListenerC2636h0());
        view.findViewById(R$id.tv_publish).setOnClickListener(new View$OnClickListenerC2638i0());
        view.findViewById(R$id.iv_back).setOnClickListener(new View$OnClickListenerC2640j0());
        this.f7238t.setOnClickListener(new View$OnClickListenerC2642k0());
        this.f7212K.setOnItemClickListener(new C2644l0());
        this.f7240v.setOnClickListener(new View$OnClickListenerC2646m0());
        this.f7210I.setOnItemChildClickListener(new C2621a());
        this.f7210I.setOnItemClickListener(new C2623b(this));
        this.f7211J.setOnItemClickListener(new C2625c());
        view.findViewById(R$id.iv_tag_close).setOnClickListener(new View$OnClickListenerC2627d());
        this.f7244z.setOnClickListener(new View$OnClickListenerC2629e());
        this.f7214M.setOnItemChildClickListener(new C2631f());
        this.f7204C.setOnClickListener(new View$OnClickListenerC2633g());
        this.f7206E.setOnFocusChangeListener(new View$OnFocusChangeListenerC2635h());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7225g = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f7226h = (FrameLayout) view.findViewById(R$id.fl_hd_task_content_bg);
        this.f7227i = (LinearLayout) view.findViewById(R$id.ll_qm_task_content_bg);
        this.f7230l = (RelativeLayout) view.findViewById(R$id.rl_task_list_bg);
        this.f7231m = (RecyclerView) view.findViewById(R$id.rv_task_list);
        this.f7232n = (LinearLayout) view.findViewById(R$id.ll_publish_bg);
        this.f7233o = (LinearLayout) view.findViewById(R$id.ll_add_edit_task_bg);
        this.f7234p = (TextView) view.findViewById(R$id.tv_add_task);
        this.f7235q = (LinearLayout) view.findViewById(R$id.ll_task_edit_bg);
        this.f7236r = (EditText) view.findViewById(R$id.et_task_name);
        this.f7237s = (RecyclerView) view.findViewById(R$id.rv_recommend_tag);
        this.f7238t = (TextView) view.findViewById(R$id.tv_gift_name);
        this.f7239u = (EditText) view.findViewById(R$id.et_count_name);
        this.f7240v = (TextView) view.findViewById(R$id.tv_submit);
        this.f7241w = (RecyclerView) view.findViewById(R$id.rv_gift);
        this.f7228j = (TextView) view.findViewById(R$id.tv_hd_task);
        this.f7229k = (TextView) view.findViewById(R$id.tv_qm_task);
        this.f7242x = (LinearLayout) view.findViewById(R$id.ll_tag_select_bg);
        this.f7243y = (TextView) view.findViewById(R$id.tv_task_name);
        this.f7244z = (TextView) view.findViewById(R$id.tv_tag_edit);
        this.f7202A = (RecyclerView) view.findViewById(R$id.rv_task_tag_list);
        this.f7203B = (EditText) view.findViewById(R$id.et_custom_task_name);
        this.f7204C = (ImageView) view.findViewById(R$id.iv_custom_task_add);
        this.f7205D = (TextView) view.findViewById(R$id.tv_lowest_gift_price);
        this.f7206E = (EditText) view.findViewById(R$id.et_lowest_gift_price);
        this.f7207F = (TextView) view.findViewById(R$id.tv_lowest_gift_price_tips);
        this.f7208G = view.findViewById(R$id.fl_task_tag_empty);
        this.f7209H = (ImageView) view.findViewById(R$id.iv_task_tag_empty);
        this.f7205D.setText(this.mContext.getString(R$string.fq_qm_lowest_gift_price));
        TextView textView = this.f7207F;
        Context context = this.mContext;
        int i = R$string.fq_qm_lowest_gift_price_tips;
        textView.setText(Html.fromHtml(context.getString(i, "1 - 3000")));
        GlideUtils.loadRoundCornersImage(this.mContext, this.f7225g, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f7209H, R$drawable.fq_ic_qm_task_tag_empty, 10, RoundedCornersTransformation.CornerType.ALL);
        m15165b(1);
        m15125w();
        m15127v();
        m15123x();
        m15193A();
        m15175a(7);
        m15185F();
        m15180J();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        QMTaskTagAdapter qMTaskTagAdapter = this.f7214M;
        if (qMTaskTagAdapter != null && qMTaskTagAdapter.m16915a()) {
            this.f7244z.setText(R$string.fq_qm_edit);
            this.f7214M.m16913a(false);
        }
    }

    /* renamed from: A */
    public final void m15193A() {
        ((DefaultItemAnimator) this.f7202A.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.m13979h(0);
        flexboxLayoutManager.m13978i(1);
        flexboxLayoutManager.m13977j(0);
        flexboxLayoutManager.m13980g(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R$drawable.fq_qm_list_item_divider));
        this.f7202A.setLayoutManager(flexboxLayoutManager);
        this.f7214M = new QMTaskTagAdapter(R$layout.fq_item_list_qm_status_tag);
        this.f7202A.setAdapter(this.f7214M);
        this.f7214M.bindToRecyclerView(this.f7202A);
    }

    /* renamed from: D */
    public final void m15189D() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.f7210I.getData()) {
            qMInteractTaskEntity.isSelected = false;
        }
        this.f7210I.notifyDataSetChanged();
    }

    /* renamed from: E */
    public final void m15187E() {
        this.f7219R = "";
        this.f7215N = "";
        this.f7217P = "";
        this.f7216O = "";
        this.f7218Q = "";
        this.f7236r.setText("");
        this.f7239u.setText("");
        this.f7238t.setText("");
        this.f7222U = null;
        this.f7223V = -1;
        this.f7211J.m16926a(-1);
        this.f7212K.m17011a(-1);
        m15166a((String) null);
        List<String> list = this.f7221T;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: F */
    public final void m15185F() {
        ApiRetrofit.getInstance().getApiService().chargeTaskListService(new RequestParams().getDefaultParams()).m484c(new C2639j(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2637i(this.mContext));
    }

    /* renamed from: r */
    public final List<String> m15133r() {
        ArrayList arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.f7210I.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return arrayList;
    }

    /* renamed from: t */
    public final String m15130t() {
        ArrayList arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.f7210I.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return C5970b0.m1621a(arrayList);
    }

    /* renamed from: v */
    public final void m15127v() {
        this.f7212K = new HdGiftSelectAdapter(R$layout.fq_item_grid_hd_gift_select, true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        RVDividerGiftAdapter rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R$color.fq_qm_primary_light, true);
        this.f7241w.setAdapter(this.f7212K);
        this.f7241w.setLayoutManager(gridLayoutManager);
        this.f7241w.addItemDecoration(rVDividerGiftAdapter);
        this.f7212K.bindToRecyclerView(this.f7241w);
        m15152d(false);
    }

    /* renamed from: w */
    public final void m15125w() {
        this.f7213L = new QMTaskListEmptyView(this.mContext, 57);
        ((DefaultItemAnimator) this.f7231m.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f7231m.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7210I = new QMInteractTaskAdapter(R$layout.fq_item_list_qm_hd_task);
        this.f7231m.setAdapter(this.f7210I);
        this.f7210I.bindToRecyclerView(this.f7231m);
        this.f7210I.setEmptyView(this.f7213L);
    }

    /* renamed from: x */
    public final void m15123x() {
        ((DefaultItemAnimator) this.f7237s.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.m13979h(0);
        flexboxLayoutManager.m13978i(1);
        flexboxLayoutManager.m13977j(0);
        flexboxLayoutManager.m13980g(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R$drawable.fq_qm_list_item_divider));
        this.f7237s.setLayoutManager(flexboxLayoutManager);
        this.f7211J = new QMTagAdapter(R$layout.fq_item_list_qm_recommend_tag);
        this.f7237s.setAdapter(this.f7211J);
        this.f7211J.bindToRecyclerView(this.f7237s);
    }

    /* renamed from: d */
    public final void m15152d(boolean z) {
        List<GiftDownloadItemEntity> c = GiftDownLoadManager.m4388g().m4398c();
        if (z || c == null || c.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).m484c(new C2628d0(this)).m522a(new C2626c0()).m479d(new C2624b0(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2622a0(this.mContext));
        } else {
            Observable.m503a(GiftDownLoadManager.m4388g().m4398c()).m522a((Function) new C2632f0()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2630e0());
        }
    }

    /* renamed from: e */
    public final void m15149e(String str) {
        ApiRetrofit.getInstance().getApiService().chargeTaskUpdateService(new RequestParams().getInteractTaskUpdateParams(str, this.f7218Q, this.f7215N, this.f7216O, this.f7217P)).m484c(new C2645m(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2643l(this.mContext, str));
    }

    /* renamed from: f */
    public final List<GiftDownloadItemEntity> m15146f(List<GiftDownloadItemEntity> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (!giftDownloadItemEntity.isLuckyGift() && !giftDownloadItemEntity.isScoreGift()) {
                    arrayList.add(giftDownloadItemEntity);
                }
            }
            return m15158b(arrayList);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final void m15165b(int i) {
        this.f7224f = i;
        int i2 = 0;
        this.f7230l.setVisibility(i == 1 ? 0 : 4);
        this.f7233o.setVisibility((i == 3 || i == 4 || i == 5) ? 0 : 4);
        this.f7235q.setVisibility((i == 3 || i == 4) ? 0 : 4);
        RecyclerView recyclerView = this.f7241w;
        if (i != 5) {
            i2 = 4;
        }
        recyclerView.setVisibility(i2);
        this.f7234p.setText(i == 4 ? R$string.fq_qm_edit_interact_task : R$string.fq_qm_add_interact_task);
        if (i == 3) {
            m15187E();
        }
    }

    /* renamed from: a */
    public final void m15175a(int i) {
        int i2 = 0;
        boolean z = i == 7;
        this.f7228j.setTextColor(ContextCompat.getColor(this.mContext, z ? R$color.fq_qm_primary : R$color.fq_qm_gray));
        this.f7228j.setBackgroundResource(z ? R$drawable.fq_qm_tab_white_bg : 0);
        this.f7229k.setTextColor(ContextCompat.getColor(this.mContext, !z ? R$color.fq_qm_primary : R$color.fq_qm_gray));
        this.f7229k.setBackgroundResource(!z ? R$drawable.fq_qm_tab_white_bg : 0);
        this.f7226h.setVisibility(z ? 0 : 4);
        LinearLayout linearLayout = this.f7227i;
        if (z) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
        SoftKeyboardUtils.m1631a(getDialog());
    }

    /* renamed from: b */
    public final void m15159b(String str, int i) {
        ApiRetrofit.getInstance().getApiService().chargeTaskDelService(new RequestParams().getTaskIdParams(str)).m484c(new C2648o(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2647n(this.mContext, i));
    }

    /* renamed from: a */
    public final void m15166a(String str) {
        this.f7218Q = str;
        if (TextUtils.isEmpty(str)) {
            this.f7242x.setVisibility(8);
            this.f7236r.setVisibility(0);
            this.f7236r.setText("");
            this.f7236r.setEnabled(true);
            this.f7243y.setText("");
            this.f7211J.m16926a(-1);
            return;
        }
        this.f7242x.setVisibility(0);
        this.f7236r.setVisibility(8);
        this.f7236r.setEnabled(false);
        this.f7236r.setText(str);
        this.f7243y.setText(str);
    }

    /* renamed from: b */
    public final List<GiftDownloadItemEntity> m15158b(List<GiftDownloadItemEntity> list) {
        int size;
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.isEmpty() || (size = arrayList.size() % 4) <= 0) {
            return arrayList;
        }
        int i = 4 - size;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(null);
        }
        return arrayList;
    }

    /* renamed from: b */
    public final boolean m15160b(String str) {
        List<QMInteractTaskEntity> data = this.f7214M.getData();
        if (data == null || data.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            if (TextUtils.equals(str, qMInteractTaskEntity.taskName)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m15174a(QMInteractTaskEntity qMInteractTaskEntity) {
        List<QMInteractTaskEntity> data;
        if (qMInteractTaskEntity != null) {
            m15166a(qMInteractTaskEntity.taskName);
            this.f7222U = qMInteractTaskEntity;
            this.f7219R = qMInteractTaskEntity.taskId;
            this.f7216O = qMInteractTaskEntity.giftUrl;
            this.f7217P = qMInteractTaskEntity.giftNum;
            this.f7215N = qMInteractTaskEntity.giftMarkId;
            String str = "";
            int i = 0;
            if (!TextUtils.isEmpty(this.f7215N)) {
                List<GiftDownloadItemEntity> data2 = this.f7212K.getData();
                GiftDownloadItemEntity giftDownloadItemEntity = null;
                int i2 = 0;
                while (true) {
                    if (i2 >= data2.size()) {
                        i2 = -1;
                        break;
                    }
                    giftDownloadItemEntity = data2.get(i2);
                    if (giftDownloadItemEntity != null && TextUtils.equals(this.f7215N, giftDownloadItemEntity.markId)) {
                        break;
                    }
                    i2++;
                }
                if (giftDownloadItemEntity == null || i2 <= -1) {
                    this.f7212K.m17011a(-1);
                    this.f7238t.setText(str);
                } else {
                    this.f7212K.m17011a(i2);
                    this.f7238t.setText(this.f7212K.m17010a(giftDownloadItemEntity));
                }
            }
            if (!TextUtils.isEmpty(this.f7218Q) && (data = this.f7211J.getData()) != null && !data.isEmpty()) {
                while (true) {
                    if (i >= data.size()) {
                        i = -1;
                        break;
                    } else if (TextUtils.equals(this.f7218Q, data.get(i).taskName)) {
                        break;
                    } else {
                        i++;
                    }
                }
                this.f7211J.m16926a(i);
            }
            EditText editText = this.f7239u;
            if (!TextUtils.isEmpty(this.f7217P)) {
                str = this.f7217P;
            }
            editText.setText(str);
        }
    }
}
