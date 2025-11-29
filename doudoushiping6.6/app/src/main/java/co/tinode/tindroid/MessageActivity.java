package co.tinode.tindroid;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.Toolbar;
import android.util.Base64;
import android.view.ContextMenu;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tindroid.widgets.BottomDialog;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tindroid.widgets.input.ChatViewAgent;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.JCDialogUtil;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.JCPayTypeData;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.view.RoundDateTextView;
import p477jc.magicindicator.MagicIndicator;
import p477jc.magicindicator.ViewPagerHelper;
import p477jc.magicindicator.buildins.UIUtil;
import p477jc.magicindicator.buildins.commonnavigator.CommonNavigator;
import p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p477jc.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p477jc.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import p477jc.mall.p487e.AbstractC18987d;
import p477jc.mall.p488f.AbstractC18998e;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class MessageActivity extends JCCoreBasicActivity implements AbstractC18998e {

    /* renamed from: t */
    public static MessageActivity f3700t;

    /* renamed from: b */
    public Toolbar f3702b;

    /* renamed from: c */
    public ViewPager f3703c;

    /* renamed from: d */
    public AbstractC18987d f3704d;

    /* renamed from: e */
    public AgentMessageFragment f3705e;

    /* renamed from: f */
    public OrderDetailFragment f3706f;

    /* renamed from: g */
    public TextView f3707g;

    /* renamed from: h */
    public RoundDateTextView f3708h;

    /* renamed from: i */
    public ImageView f3709i;

    /* renamed from: j */
    public BottomDialog f3710j;

    /* renamed from: l */
    public BGAPhotoHelper f3712l;

    /* renamed from: m */
    public SkeletonScreen f3713m;

    /* renamed from: n */
    public LinearLayout f3714n;

    /* renamed from: o */
    public TextView f3715o;

    /* renamed from: a */
    public int f3701a = 9;

    /* renamed from: k */
    public boolean f3711k = false;

    /* renamed from: p */
    public DialogInterface.OnClickListener f3716p = new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.9
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            } else {
                ((MessagePresenterImpl) MessageActivity.this.f3704d).m68501a();
            }
        }
    };

    /* renamed from: q */
    public View.OnClickListener f3717q = new View.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.10
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f3704d;
            if (messagePresenterImpl.f3907i != null) {
                JCCoreHttpInterface.getInstance().orderUpdate(messagePresenterImpl.f3907i.getId(), 1, new MessagePresenterImpl.C177835(1));
            }
        }
    };

    /* renamed from: r */
    public View.OnClickListener f3718r = new View.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.11
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f3704d;
            if (messagePresenterImpl.f3907i != null) {
                JCCoreHttpInterface.getInstance().orderUpdate(messagePresenterImpl.f3907i.getId(), 2, new MessagePresenterImpl.C177835(2));
            }
        }
    };

    /* renamed from: s */
    public DialogUtil.PaywayListListener f3719s = new DialogUtil.PaywayListListener() { // from class: co.tinode.tindroid.MessageActivity.21
        @Override // co.tinode.tindroid.widgets.DialogUtil.PaywayListListener
        public void onSelectListener(String str) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            } else {
                MessageActivity.this.m68558a(str);
            }
        }
    };

    /* renamed from: co.tinode.tindroid.MessageActivity$12 */
    /* loaded from: classes2.dex */
    public class RunnableC138512 implements Runnable {
        public RunnableC138512() {
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 272
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.MessageActivity.RunnableC138512.run():void");
        }
    }

    /* renamed from: co.tinode.tindroid.MessageActivity$31 */
    /* loaded from: classes2.dex */
    public class RunnableC140731 implements Runnable {
        public final /* synthetic */ StoredMessage val$sm;

        public RunnableC140731(StoredMessage storedMessage) {
            this.val$sm = storedMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC18987d dVar;
            AgentMessageFragment agentMessageFragment = MessageActivity.this.f3705e;
            StoredMessage storedMessage = this.val$sm;
            MessageActivity messageActivity = (MessageActivity) agentMessageFragment.getActivity();
            if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null && ((MessagePresenterImpl) dVar).f3905g != null) {
                agentMessageFragment.m68597b(storedMessage);
                agentMessageFragment.f3522a.addToStart(storedMessage, true);
                agentMessageFragment.m68601a();
                agentMessageFragment.m68598a(storedMessage);
            }
        }
    }

    /* renamed from: co.tinode.tindroid.MessageActivity$35 */
    /* loaded from: classes2.dex */
    public class RunnableC141135 implements Runnable {
        public RunnableC141135() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JCDialogUtil.showBanDialog(MessageActivity.this);
        }
    }

    /* loaded from: classes2.dex */
    public class SectionsPagerAdapter extends FragmentPagerAdapter {
        public final Context mContext;

        public SectionsPagerAdapter(Context context, FragmentManager fragmentManager) {
            super(fragmentManager);
            this.mContext = context;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return i == 0 ? MessageActivity.this.f3705e : MessageActivity.this.f3706f;
        }
    }

    /* renamed from: a */
    public void m68564a() {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.6
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity messageActivity = MessageActivity.this;
                if (messageActivity != null && !messageActivity.isFinishing()) {
                    MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f3704d;
                    if (messagePresenterImpl.f3907i != null) {
                        if (messagePresenterImpl.f3907i.getStatus() == 3) {
                            MessageActivity messageActivity2 = MessageActivity.this;
                            DialogUtil.showOrdercancleDialog(messageActivity2, messageActivity2.f3716p);
                        } else if (((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getStatus() == 4) {
                            MessageActivity messageActivity3 = MessageActivity.this;
                            if (((MessagePresenterImpl) messageActivity3.f3704d).f3923y) {
                                JCDialogUtil.showBanDialog(messageActivity3);
                            } else {
                                DialogUtil.showOrderCloseDialog(messageActivity3, messageActivity3.f3716p);
                            }
                        } else if (((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getStatus() == 5) {
                            MessageActivity messageActivity4 = MessageActivity.this;
                            DialogUtil.showOrderTimeoutDialog(messageActivity4, messageActivity4.f3716p);
                        } else if (((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getStatus() != 6) {
                            if (((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getStatus() == 7) {
                                DialogUtil.showNotpassDialog(MessageActivity.this);
                            } else if (((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getStatus() == 2) {
                                MessageActivity messageActivity5 = MessageActivity.this;
                                DialogUtil.showOrderOKDialog(messageActivity5, ((MessagePresenterImpl) messageActivity5.f3704d).f3907i, messageActivity5.f3716p, messageActivity5.f3717q, messageActivity5.f3718r);
                            } else {
                                ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getStatus();
                            }
                        }
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public void m68563a(int i) {
        MsgListAdapter msgListAdapter;
        AgentMessageFragment agentMessageFragment = this.f3705e;
        if (agentMessageFragment != null && (msgListAdapter = agentMessageFragment.f3522a) != null) {
            List messageList = msgListAdapter.getMessageList();
            if (agentMessageFragment.f3522a != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= messageList.size()) {
                        i2 = -1;
                        break;
                    }
                    StoredMessage storedMessage = (StoredMessage) messageList.get(i2);
                    if (storedMessage.seq == i) {
                        storedMessage.setLight(true);
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    agentMessageFragment.f3523b.getMessageListView().scrollToPosition(i2);
                    agentMessageFragment.f3522a.notifyItemChanged(i2);
                }
            }
        }
    }

    /* renamed from: a */
    public void m68562a(final int i, final int i2, final long j, final long j2) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.5
            /* JADX WARN: Code restructure failed: missing block: B:10:0x0072, code lost:
                if (r4 > (r9 * 0.25d)) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:11:0x0075, code lost:
                r11.this$0.f3708h.setTextColor(android.graphics.Color.parseColor("#FF5224"));
                r0 = r11.this$0.f3708h;
                r1 = "#F6E4DF";
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x00b3, code lost:
                if (r6 == 8) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0041, code lost:
                if (r4 > (r9 * 0.25d)) goto L23;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 251
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.MessageActivity.RunnableC14155.run():void");
            }
        });
    }

    /* renamed from: a */
    public void m68561a(final long j) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.30
            @Override // java.lang.Runnable
            public void run() {
                AbstractC18987d dVar;
                ComTopic<VxCard> comTopic;
                AgentMessageFragment agentMessageFragment = MessageActivity.this.f3705e;
                long j2 = j;
                MessageActivity messageActivity = (MessageActivity) agentMessageFragment.getActivity();
                if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null && (comTopic = ((MessagePresenterImpl) dVar).f3905g) != null) {
                    StoredMessage loadMessageById = MessageDb.loadMessageById(comTopic, j2);
                    agentMessageFragment.m68597b(loadMessageById);
                    agentMessageFragment.m68598a(loadMessageById);
                    agentMessageFragment.m68601a();
                }
            }
        });
    }

    /* renamed from: a */
    public void m68560a(Bundle bundle) {
        BGAPhotoPreviewActivity.IntentBuilder previewPhotosMulti;
        byte[] byteArray = bundle.getByteArray("image");
        if (byteArray != null) {
            previewPhotosMulti = new BGAPhotoPreviewActivity.IntentBuilder(this).saveImgDir(null);
            previewPhotosMulti.previewPhotosByte(byteArray);
        } else {
            String string = bundle.getString("ref");
            if (!JCCoreHttpInterface.isNull(string)) {
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(string);
                previewPhotosMulti = new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList);
            } else {
                return;
            }
        }
        startActivity(previewPhotosMulti.build());
        this.f3711k = true;
    }

    /* renamed from: a */
    public void m68557a(final boolean z) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                AgentMessageFragment agentMessageFragment = MessageActivity.this.f3705e;
                agentMessageFragment.f3523b.getPtrLayout().setPullToRefresh(z);
            }
        });
    }

    /* renamed from: b */
    public void m68556b() {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.f3706f.m68525a();
            }
        });
    }

    /* renamed from: b */
    public void m68555b(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
            this.f3712l = bGAPhotoHelper;
            try {
                startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
            } catch (Exception unused) {
                BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
            }
        }
        this.f3711k = true;
    }

    /* renamed from: b */
    public void m68554b(final long j) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.33
            @Override // java.lang.Runnable
            public void run() {
                AbstractC18987d dVar;
                MessagePresenterImpl messagePresenterImpl;
                ComTopic<VxCard> comTopic;
                StoredMessage loadMessageById;
                AgentMessageFragment agentMessageFragment = MessageActivity.this.f3705e;
                long j2 = j;
                MessageActivity messageActivity = (MessageActivity) agentMessageFragment.getActivity();
                if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null && (comTopic = (messagePresenterImpl = (MessagePresenterImpl) dVar).f3905g) != null && messagePresenterImpl.f3907i != null && (loadMessageById = MessageDb.loadMessageById(comTopic, j2)) != null) {
                    agentMessageFragment.m68597b(loadMessageById);
                    agentMessageFragment.f3522a.updateMessage(loadMessageById);
                }
            }
        });
    }

    /* renamed from: b */
    public void m68553b(final StoredMessage storedMessage) {
        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageActivity.36
            /* JADX WARN: Removed duplicated region for block: B:103:0x020c A[Catch: all -> 0x0216, Exception -> 0x0218, TryCatch #5 {Exception -> 0x0218, blocks: (B:20:0x0053, B:23:0x006a, B:24:0x006f, B:26:0x008d, B:27:0x00a6, B:28:0x00ac, B:30:0x00b5, B:32:0x00bb, B:33:0x00bf, B:34:0x00c5, B:36:0x00cd, B:41:0x00d8, B:44:0x00e3, B:61:0x0105, B:62:0x010e, B:63:0x0111, B:70:0x0122, B:76:0x0130, B:78:0x013d, B:81:0x0153, B:82:0x0157, B:84:0x0170, B:88:0x0179, B:90:0x017d, B:92:0x0181, B:96:0x018d, B:97:0x01c8, B:99:0x01ce, B:100:0x01d3, B:102:0x0208, B:103:0x020c, B:104:0x0212), top: B:138:0x0053, outer: #4 }] */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0122 A[Catch: IOException -> 0x012a, all -> 0x0216, Exception -> 0x0218, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x012a, blocks: (B:33:0x00bf, B:41:0x00d8, B:44:0x00e3, B:61:0x0105, B:70:0x0122), top: B:132:0x00bf }] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x013d A[Catch: all -> 0x0216, Exception -> 0x0218, TryCatch #5 {Exception -> 0x0218, blocks: (B:20:0x0053, B:23:0x006a, B:24:0x006f, B:26:0x008d, B:27:0x00a6, B:28:0x00ac, B:30:0x00b5, B:32:0x00bb, B:33:0x00bf, B:34:0x00c5, B:36:0x00cd, B:41:0x00d8, B:44:0x00e3, B:61:0x0105, B:62:0x010e, B:63:0x0111, B:70:0x0122, B:76:0x0130, B:78:0x013d, B:81:0x0153, B:82:0x0157, B:84:0x0170, B:88:0x0179, B:90:0x017d, B:92:0x0181, B:96:0x018d, B:97:0x01c8, B:99:0x01ce, B:100:0x01d3, B:102:0x0208, B:103:0x020c, B:104:0x0212), top: B:138:0x0053, outer: #4 }] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x014f  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0153 A[Catch: all -> 0x0216, Exception -> 0x0218, TryCatch #5 {Exception -> 0x0218, blocks: (B:20:0x0053, B:23:0x006a, B:24:0x006f, B:26:0x008d, B:27:0x00a6, B:28:0x00ac, B:30:0x00b5, B:32:0x00bb, B:33:0x00bf, B:34:0x00c5, B:36:0x00cd, B:41:0x00d8, B:44:0x00e3, B:61:0x0105, B:62:0x010e, B:63:0x0111, B:70:0x0122, B:76:0x0130, B:78:0x013d, B:81:0x0153, B:82:0x0157, B:84:0x0170, B:88:0x0179, B:90:0x017d, B:92:0x0181, B:96:0x018d, B:97:0x01c8, B:99:0x01ce, B:100:0x01d3, B:102:0x0208, B:103:0x020c, B:104:0x0212), top: B:138:0x0053, outer: #4 }] */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0170 A[Catch: all -> 0x0216, Exception -> 0x0218, TryCatch #5 {Exception -> 0x0218, blocks: (B:20:0x0053, B:23:0x006a, B:24:0x006f, B:26:0x008d, B:27:0x00a6, B:28:0x00ac, B:30:0x00b5, B:32:0x00bb, B:33:0x00bf, B:34:0x00c5, B:36:0x00cd, B:41:0x00d8, B:44:0x00e3, B:61:0x0105, B:62:0x010e, B:63:0x0111, B:70:0x0122, B:76:0x0130, B:78:0x013d, B:81:0x0153, B:82:0x0157, B:84:0x0170, B:88:0x0179, B:90:0x017d, B:92:0x0181, B:96:0x018d, B:97:0x01c8, B:99:0x01ce, B:100:0x01d3, B:102:0x0208, B:103:0x020c, B:104:0x0212), top: B:138:0x0053, outer: #4 }] */
            /* JADX WARN: Removed duplicated region for block: B:90:0x017d A[Catch: all -> 0x0216, Exception -> 0x0218, TryCatch #5 {Exception -> 0x0218, blocks: (B:20:0x0053, B:23:0x006a, B:24:0x006f, B:26:0x008d, B:27:0x00a6, B:28:0x00ac, B:30:0x00b5, B:32:0x00bb, B:33:0x00bf, B:34:0x00c5, B:36:0x00cd, B:41:0x00d8, B:44:0x00e3, B:61:0x0105, B:62:0x010e, B:63:0x0111, B:70:0x0122, B:76:0x0130, B:78:0x013d, B:81:0x0153, B:82:0x0157, B:84:0x0170, B:88:0x0179, B:90:0x017d, B:92:0x0181, B:96:0x018d, B:97:0x01c8, B:99:0x01ce, B:100:0x01d3, B:102:0x0208, B:103:0x020c, B:104:0x0212), top: B:138:0x0053, outer: #4 }] */
            /* JADX WARN: Removed duplicated region for block: B:96:0x018d A[Catch: all -> 0x0216, Exception -> 0x0218, TryCatch #5 {Exception -> 0x0218, blocks: (B:20:0x0053, B:23:0x006a, B:24:0x006f, B:26:0x008d, B:27:0x00a6, B:28:0x00ac, B:30:0x00b5, B:32:0x00bb, B:33:0x00bf, B:34:0x00c5, B:36:0x00cd, B:41:0x00d8, B:44:0x00e3, B:61:0x0105, B:62:0x010e, B:63:0x0111, B:70:0x0122, B:76:0x0130, B:78:0x013d, B:81:0x0153, B:82:0x0157, B:84:0x0170, B:88:0x0179, B:90:0x017d, B:92:0x0181, B:96:0x018d, B:97:0x01c8, B:99:0x01ce, B:100:0x01d3, B:102:0x0208, B:103:0x020c, B:104:0x0212), top: B:138:0x0053, outer: #4 }] */
            @Override // android.os.AsyncTask
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object doInBackground(java.lang.Object[] r21) {
                /*
                    Method dump skipped, instructions count: 644
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.MessageActivity.AsyncTaskC141236.doInBackground(java.lang.Object[]):java.lang.Object");
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(Object obj) {
                List<AsyncTask> list;
                super.onPostExecute(obj);
                AbstractC18987d dVar = MessageActivity.this.f3704d;
                if (dVar != null && (list = ((MessagePresenterImpl) dVar).f3924z) != null) {
                    list.remove(this);
                }
            }

            @Override // android.os.AsyncTask
            public void onPreExecute() {
                super.onPreExecute();
                AbstractC18987d dVar = MessageActivity.this.f3704d;
                if (dVar != null) {
                    ((MessagePresenterImpl) dVar).m68495a(this);
                }
            }
        }.execute(new Object[0]);
    }

    /* renamed from: c */
    public void m68552c() {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.4
            @Override // java.lang.Runnable
            public void run() {
                JCMyOrderData jCMyOrderData = ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i;
                if (jCMyOrderData != null) {
                    Tinode tinode = Cache.getTinode();
                    String userNickname = tinode.getUserNickname(Tinode.TOPIC_USR_PREFIX + jCMyOrderData.getAgentTinodeIdEncode());
                    TextView textView = MessageActivity.this.f3707g;
                    textView.setText("" + userNickname);
                    MessageActivity.this.f3709i.setBackgroundResource(Cache.getTinode().isTopicOnline(((MessagePresenterImpl) MessageActivity.this.f3704d).f3902d) ? C1528R.C1530drawable.ui_shape_icon_online : C1528R.C1530drawable.ui_shape_icon_offline);
                }
            }
        });
    }

    /* renamed from: c */
    public void m68551c(int i) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).cameraFileDir(PathUtils.getPathFile()).maxChooseCount(i == 201 ? 1 : this.f3701a).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
        this.f3711k = true;
    }

    /* renamed from: d */
    public void m68550d(int i) {
        MsgListAdapter msgListAdapter = this.f3705e.f3522a;
        if (msgListAdapter != null) {
            ArrayList<Object> arrayList = new ArrayList<>();
            List messageList = msgListAdapter.getMessageList();
            int i2 = -1;
            boolean z = false;
            for (int i3 = 0; i3 < messageList.size(); i3++) {
                StoredMessage storedMessage = (StoredMessage) messageList.get(i3);
                SpanFormatter.getDraftyType(storedMessage);
                Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
                if (!(entityByTp == null || entityByTp.getData() == null)) {
                    String str = "" + entityByTp.getData().get("ref");
                    if (JCCoreHttpInterface.isNull(str)) {
                        arrayList.add(Base64.decode("" + entityByTp.getData().get("val"), 0));
                    } else {
                        if (!str.startsWith("file")) {
                            str = Cache.getTinode().getBaseUrlStr() + str;
                        }
                        arrayList.add(str);
                    }
                    if (!z) {
                        i2++;
                        if (storedMessage.seq == i) {
                            z = true;
                        }
                    }
                }
            }
            Collections.reverse(arrayList);
            startActivity(new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList).currentPosition((i2 < 0 || i2 >= arrayList.size()) ? arrayList.size() - 1 : (arrayList.size() - 1) - i2).build());
        }
    }

    /* renamed from: e */
    public void m68549e(final int i) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.8
            @Override // java.lang.Runnable
            public void run() {
                SkeletonScreen skeletonScreen;
                int i2 = i;
                if (i2 == 0) {
                    LinearLayout linearLayout = MessageActivity.this.f3714n;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    skeletonScreen = MessageActivity.this.f3713m;
                    if (skeletonScreen == null) {
                        return;
                    }
                } else if (i2 == 1) {
                    MessageActivity messageActivity = MessageActivity.this;
                    SkeletonScreen skeletonScreen2 = messageActivity.f3713m;
                    if (skeletonScreen2 == null) {
                        messageActivity.f3713m = Skeleton.bind(messageActivity.findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton_message).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen2.show();
                    }
                    LinearLayout linearLayout2 = MessageActivity.this.f3714n;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                        return;
                    }
                    return;
                } else if (i2 == 2) {
                    LinearLayout linearLayout3 = MessageActivity.this.f3714n;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(0);
                    }
                    skeletonScreen = MessageActivity.this.f3713m;
                    if (skeletonScreen == null) {
                        return;
                    }
                } else {
                    return;
                }
                skeletonScreen.hide();
            }
        });
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(final int i, int i2, Intent intent) {
        final long j;
        final ArrayList<String> arrayList;
        if (i2 == -1) {
            if (i == 101) {
                boolean booleanExtra = intent == null ? false : intent.getBooleanExtra("issource", false);
                ArrayList<String> selectedPhotos = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                if (selectedPhotos.size() >= 1) {
                    if (!NetUtil.isNetConnect()) {
                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                        return;
                    }
                    Iterator<String> it2 = selectedPhotos.iterator();
                    while (it2.hasNext()) {
                        final String next = it2.next();
                        if (booleanExtra) {
                            ChatViewAgent chatViewAgent = this.f3705e.f3523b;
                            final StoredMessage replyMessage = chatViewAgent.getChatInputView().getReplyMessage();
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageActivity.23
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessagePresenterImpl) MessageActivity.this.f3704d).m68491a(next, replyMessage);
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null && (list = ((MessagePresenterImpl) dVar).f3924z) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null) {
                                        ((MessagePresenterImpl) dVar).m68495a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                            chatViewAgent.getChatInputView().setReplyMessage(null);
                        } else {
                            ChatViewAgent chatViewAgent2 = this.f3705e.f3523b;
                            final StoredMessage replyMessage2 = chatViewAgent2.getChatInputView().getReplyMessage();
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageActivity.24
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessagePresenterImpl) MessageActivity.this.f3704d).m68499a(i, next, 1, 3, replyMessage2);
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null && (list = ((MessagePresenterImpl) dVar).f3924z) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null) {
                                        ((MessagePresenterImpl) dVar).m68495a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                            if (replyMessage2 != null) {
                                chatViewAgent2.getChatInputView().setReplyMessage(null);
                            }
                        }
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    return;
                }
            } else if (i == 103) {
                boolean booleanExtra2 = intent == null ? false : intent.getBooleanExtra("issource", false);
                ArrayList arrayList2 = new ArrayList(Arrays.asList(this.f3712l.getCameraFilePath()));
                if (arrayList2.size() >= 1) {
                    if (!NetUtil.isNetConnect()) {
                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                        return;
                    }
                    final String str = (String) arrayList2.get(0);
                    if (booleanExtra2) {
                        ChatViewAgent chatViewAgent3 = this.f3705e.f3523b;
                        final StoredMessage replyMessage3 = chatViewAgent3.getChatInputView().getReplyMessage();
                        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageActivity.25
                            @Override // android.os.AsyncTask
                            public Object doInBackground(Object[] objArr) {
                                ((MessagePresenterImpl) MessageActivity.this.f3704d).m68491a(str, replyMessage3);
                                return null;
                            }

                            @Override // android.os.AsyncTask
                            public void onPostExecute(Object obj) {
                                List<AsyncTask> list;
                                super.onPostExecute(obj);
                                AbstractC18987d dVar = MessageActivity.this.f3704d;
                                if (dVar != null && (list = ((MessagePresenterImpl) dVar).f3924z) != null) {
                                    list.remove(this);
                                }
                            }

                            @Override // android.os.AsyncTask
                            public void onPreExecute() {
                                super.onPreExecute();
                                AbstractC18987d dVar = MessageActivity.this.f3704d;
                                if (dVar != null) {
                                    ((MessagePresenterImpl) dVar).m68495a(this);
                                }
                            }
                        }.execute(new Object[0]);
                        chatViewAgent3.getChatInputView().setReplyMessage(null);
                    } else {
                        ChatViewAgent chatViewAgent4 = this.f3705e.f3523b;
                        final StoredMessage replyMessage4 = chatViewAgent4.getChatInputView().getReplyMessage();
                        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageActivity.26
                            @Override // android.os.AsyncTask
                            public Object doInBackground(Object[] objArr) {
                                ((MessagePresenterImpl) MessageActivity.this.f3704d).m68499a(i, str, 1, 3, replyMessage4);
                                return null;
                            }

                            @Override // android.os.AsyncTask
                            public void onPostExecute(Object obj) {
                                List<AsyncTask> list;
                                super.onPostExecute(obj);
                                AbstractC18987d dVar = MessageActivity.this.f3704d;
                                if (dVar != null && (list = ((MessagePresenterImpl) dVar).f3924z) != null) {
                                    list.remove(this);
                                }
                            }

                            @Override // android.os.AsyncTask
                            public void onPreExecute() {
                                super.onPreExecute();
                                AbstractC18987d dVar = MessageActivity.this.f3704d;
                                if (dVar != null) {
                                    ((MessagePresenterImpl) dVar).m68495a(this);
                                }
                            }
                        }.execute(new Object[0]);
                        if (replyMessage4 != null) {
                            chatViewAgent4.getChatInputView().setReplyMessage(null);
                        }
                    }
                } else {
                    return;
                }
            } else if (i == 201) {
                boolean booleanExtra3 = intent == null ? false : intent.getBooleanExtra("issource", false);
                arrayList = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                if (arrayList.size() >= 1) {
                    Map<String, Object> map = ((MessagePresenterImpl) this.f3704d).f3912n;
                    if (map == null || !map.containsKey("msgId")) {
                        j = -1;
                    } else {
                        j = Long.parseLong("" + map.get("msgId"));
                    }
                    if (j >= 1) {
                        if (!NetUtil.isNetConnect()) {
                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                            return;
                        }
                        if (booleanExtra3) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageActivity.27
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessagePresenterImpl) MessageActivity.this.f3704d).m68497a(j, (String) arrayList.get(0));
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null && (list = ((MessagePresenterImpl) dVar).f3924z) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null) {
                                        ((MessagePresenterImpl) dVar).m68495a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                        }
                        ((MessagePresenterImpl) this.f3704d).m68496a(j, arrayList.get(0), 1, 3);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (i == 202) {
                boolean booleanExtra4 = intent == null ? false : intent.getBooleanExtra("issource", false);
                arrayList = new ArrayList<>(Arrays.asList(this.f3712l.getCameraFilePath()));
                if (arrayList.size() >= 1) {
                    Map<String, Object> map2 = ((MessagePresenterImpl) this.f3704d).f3912n;
                    if (map2 == null || !map2.containsKey("msgId")) {
                        j = -1;
                    } else {
                        j = Long.parseLong("" + map2.get("msgId"));
                    }
                    if (j >= 1) {
                        if (!NetUtil.isNetConnect()) {
                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                            return;
                        }
                        if (booleanExtra4) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageActivity.28
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessagePresenterImpl) MessageActivity.this.f3704d).m68497a(j, (String) arrayList.get(0));
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null && (list = ((MessagePresenterImpl) dVar).f3924z) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18987d dVar = MessageActivity.this.f3704d;
                                    if (dVar != null) {
                                        ((MessagePresenterImpl) dVar).m68495a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                        }
                        ((MessagePresenterImpl) this.f3704d).m68496a(j, arrayList.get(0), 1, 3);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_message);
        f3700t = this;
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3702b = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        LinearLayout linearLayout = (LinearLayout) findViewById(C1528R.C1531id.jccore_layout_error);
        this.f3714n = linearLayout;
        linearLayout.setVisibility(8);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3715o = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((MessagePresenterImpl) MessageActivity.this.f3704d).m68484e();
            }
        });
        this.f3708h = (RoundDateTextView) findViewById(C1528R.C1531id.tv_orderTimeOut);
        this.f3707g = (TextView) findViewById(C1528R.C1531id.tv_agentNickname);
        this.f3709i = (ImageView) findViewById(C1528R.C1531id.iv_online_status);
        this.f3704d = new MessagePresenterImpl(this, this, getIntent().getStringExtra("topic"), getIntent().getStringExtra("orderId"), getIntent().getIntExtra("orderType", 2));
        AgentMessageFragment agentMessageFragment = new AgentMessageFragment();
        agentMessageFragment.setArguments(new Bundle());
        this.f3705e = agentMessageFragment;
        OrderDetailFragment orderDetailFragment = new OrderDetailFragment();
        orderDetailFragment.setArguments(new Bundle());
        this.f3706f = orderDetailFragment;
        SectionsPagerAdapter sectionsPagerAdapter = new SectionsPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = (ViewPager) findViewById(C1528R.C1531id.view_pager);
        this.f3703c = viewPager;
        viewPager.setAdapter(sectionsPagerAdapter);
        MagicIndicator magicIndicator = (MagicIndicator) findViewById(C1528R.C1531id.tabs);
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() { // from class: co.tinode.tindroid.MessageActivity.2
            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                return 2;
            }

            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setMode(2);
                linePagerIndicator.setLineWidth(UIUtil.dip2px(context, 140.0d));
                linePagerIndicator.setYOffset(UIUtil.dip2px(context, 2.0d));
                linePagerIndicator.setColors(Integer.valueOf(JCUITemplateUtil.getInstance().getThemeColor()));
                return linePagerIndicator;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView getTitleView(android.content.Context r2, final int r3) {
                /*
                    r1 = this;
                    jc.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView r0 = new jc.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView
                    r0.<init>(r2)
                    if (r3 != 0) goto Ld
                    java.lang.String r2 = "代理会话"
                L9:
                    r0.setText(r2)
                    goto L13
                Ld:
                    r2 = 1
                    if (r3 != r2) goto L13
                    java.lang.String r2 = "订单详情"
                    goto L9
                L13:
                    java.lang.String r2 = "#999999"
                    int r2 = android.graphics.Color.parseColor(r2)
                    r0.setNormalColor(r2)
                    co.tinode.tindroid.JCUITemplateUtil r2 = co.tinode.tindroid.JCUITemplateUtil.getInstance()
                    int r2 = r2.getThemeColor()
                    r0.setSelectedColor(r2)
                    co.tinode.tindroid.MessageActivity r2 = co.tinode.tindroid.MessageActivity.this
                    int r2 = co.tinode.tinodesdk.basic.JCUtil.getScreenWidth(r2)
                    int r2 = r2 / 2
                    r0.setWidth(r2)
                    r2 = 1098907648(0x41800000, float:16.0)
                    r0.setTextSize(r2)
                    co.tinode.tindroid.MessageActivity$2$1 r2 = new co.tinode.tindroid.MessageActivity$2$1
                    r2.<init>()
                    r0.setOnClickListener(r2)
                    int r2 = android.os.Build.VERSION.SDK_INT
                    r3 = 21
                    if (r2 < r3) goto L4a
                    int r2 = co.tinode.tindroid.C1528R.C1530drawable.jccore_button_tab
                    r0.setBackgroundResource(r2)
                L4a:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.MessageActivity.C13932.getTitleView(android.content.Context, int):jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView");
            }
        });
        magicIndicator.setNavigator(commonNavigator);
        commonNavigator.getTitleContainer();
        ViewPagerHelper.bind(magicIndicator, this.f3703c);
        ((MessagePresenterImpl) this.f3704d).m68484e();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC18987d dVar = this.f3704d;
        if (dVar != null) {
            List<AsyncTask> list = ((MessagePresenterImpl) dVar).f3924z;
            if (list != null) {
                for (AsyncTask asyncTask : list) {
                    if (asyncTask != null) {
                        asyncTask.cancel(true);
                    }
                }
            }
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f3704d;
            CountDownTimer countDownTimer = messagePresenterImpl.f3908j;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                messagePresenterImpl.f3908j = null;
            }
            messagePresenterImpl.m68489b();
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f3711k) {
            this.f3711k = false;
            return;
        }
        MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f3704d;
        Timer timer = messagePresenterImpl.f3917s;
        if (timer != null) {
            timer.cancel();
            messagePresenterImpl.f3917s = null;
        }
        messagePresenterImpl.m68487c();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103 || i == 202) {
            if (iArr.length > 0 && iArr[0] == 0) {
                BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                this.f3712l = bGAPhotoHelper;
                try {
                    startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
                } catch (Exception unused) {
                    BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
                }
                this.f3711k = true;
                return;
            }
        } else if (i != 101 && i != 201) {
            return;
        } else {
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).cameraFileDir(PathUtils.getPathFile()).maxChooseCount(i == 201 ? 1 : this.f3701a).selectedPhotos(null).pauseOnScroll(false).build(), i);
                this.f3711k = true;
                return;
            }
        }
        JCCoreApplication.showJcToast("权限被拒绝");
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.f3711k) {
            final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f3704d;
            if (messagePresenterImpl != null) {
                Cache.getTinode().setListener(messagePresenterImpl.f3898A);
                if (!messagePresenterImpl.f3913o) {
                    messagePresenterImpl.m68482g();
                }
                Timer timer = messagePresenterImpl.f3917s;
                if (timer != null) {
                    timer.cancel();
                }
                Timer timer2 = new Timer();
                messagePresenterImpl.f3917s = timer2;
                timer2.schedule(new TimerTask() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.14
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        messagePresenterImpl.m68487c();
                    }
                }, C6676a.f21793f, C6676a.f21793f);
                new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.15
                    @Override // java.lang.Runnable
                    public void run() {
                        messagePresenterImpl.m68490a(false);
                    }
                }, 3000L);
                return;
            }
            throw null;
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    /* renamed from: a */
    public void m68559a(StoredMessage storedMessage) {
        HashMap hashMap = new HashMap();
        hashMap.put("msgId", Long.valueOf(storedMessage.f3951id));
        BottomDialog bottomDialog = new BottomDialog(this, 2, new BottomDialog.OnBottonItemClickListener() { // from class: co.tinode.tindroid.MessageActivity.22
            @Override // co.tinode.tindroid.widgets.BottomDialog.OnBottonItemClickListener
            public void itemclick(BottomDialog.ITEM item, int i, Map<String, Object> map) {
                int i2;
                int i3;
                MessageActivity messageActivity = MessageActivity.this;
                ((MessagePresenterImpl) messageActivity.f3704d).f3912n = map;
                if (i == 1) {
                    if (BottomDialog.ITEM.ITEM1 == item) {
                        i3 = 101;
                        messageActivity.m68551c(i3);
                    } else if (BottomDialog.ITEM.ITEM2 == item) {
                        i2 = 103;
                        messageActivity.m68555b(i2);
                    }
                } else if (i != 2) {
                } else {
                    if (BottomDialog.ITEM.ITEM1 == item) {
                        i3 = 201;
                        messageActivity.m68551c(i3);
                    } else if (BottomDialog.ITEM.ITEM2 == item) {
                        i2 = 202;
                        messageActivity.m68555b(i2);
                    }
                }
            }
        }, hashMap);
        this.f3710j = bottomDialog;
        bottomDialog.showDialog();
    }

    /* renamed from: a */
    public void m68558a(String str) {
        final JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(str);
        final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f3704d;
        if (messagePresenterImpl.f3907i != null) {
            ((MessageActivity) messagePresenterImpl.f3901c).showWaitDialog();
            JCCoreHttpInterface.getInstance().orderUpdatePayWay(messagePresenterImpl.f3907i.getId(), payTypeByPayWayName.getPayWayId(), new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.19
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str2, ResponseBean responseBean) {
                    JCCoreApplication.showJcToast(str2);
                    ((MessageActivity) messagePresenterImpl.f3901c).hideWwatDialog();
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    messagePresenterImpl.m68493a(JCUIInterface.getInstance().parseDrafty4JCPayWayList(messagePresenterImpl.f3903e, 7, payTypeByPayWayName.getName(), messagePresenterImpl.f3907i.getShouldAmount()));
                    messagePresenterImpl.f3907i.setPayWay(payTypeByPayWayName.getPayWayId());
                    ((MessageActivity) messagePresenterImpl.f3901c).m68556b();
                    ((MessageActivity) messagePresenterImpl.f3901c).hideWwatDialog();
                }
            });
        }
    }
}
