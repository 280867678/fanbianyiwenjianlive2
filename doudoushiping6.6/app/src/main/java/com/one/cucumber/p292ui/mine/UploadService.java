package com.one.cucumber.p292ui.mine;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.SplitFileInfo;
import com.one.cucumber.entity.UploadInfo;
import com.one.cucumber.entity.event.VideoUploadEvent;
import com.one.cucumber.p278c.p279a.C8883h;
import com.one.cucumber.p282e.p284b.C8945d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10722v;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.mine.UploadService */
/* loaded from: classes4.dex */
public class UploadService extends Service {

    /* renamed from: a */
    public UploadInfo f33318a;

    /* renamed from: b */
    private ArrayList<SplitFileInfo.Block> f33319b;

    /* renamed from: c */
    private C8883h f33320c;

    /* renamed from: com.one.cucumber.ui.mine.UploadService$a */
    /* loaded from: classes4.dex */
    public interface AbstractC9924a {
        /* renamed from: a */
        void mo38758a(SplitFileInfo.Block block, long j, long j2, boolean z);

        /* renamed from: a */
        void mo38757a(UploadInfo uploadInfo);

        /* renamed from: a */
        void mo38756a(UploadInfo uploadInfo, int i);

        /* renamed from: a */
        void mo38755a(UploadInfo uploadInfo, SplitFileInfo.Block block);

        /* renamed from: a */
        void mo38754a(UploadInfo uploadInfo, Throwable th);

        /* renamed from: b */
        void mo38753b(UploadInfo uploadInfo, SplitFileInfo.Block block);
    }

    /* renamed from: com.one.cucumber.ui.mine.UploadService$b */
    /* loaded from: classes4.dex */
    public static class C9925b {

        /* renamed from: a */
        static final int f33321a = 1;

        /* renamed from: b */
        static final int f33322b = 2;

        /* renamed from: c */
        static final int f33323c = 3;

        /* renamed from: d */
        static final int f33324d = 4;

        /* renamed from: e */
        static final int f33325e = 5;

        /* renamed from: f */
        static final int f33326f = 6;
    }

    /* renamed from: a */
    private String m38769a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "等待上传" : C9025c.C9102z.C9112j.f30163l : "已停止" : "上传中";
    }

    /* renamed from: a */
    public static void m38767a(Context context, ServiceConnection serviceConnection) {
        try {
            Intent intent = new Intent(context, UploadService.class);
            if (!C10680c.m36334a(context, UploadService.class.getName())) {
                C10722v.m36055a("启动上传服务");
                context.startService(intent);
            }
            C10722v.m36055a("开始绑定服务");
            context.bindService(intent, serviceConnection, 1);
        } catch (Exception e) {
            C10722v.m36055a("绑定异常：", e);
        }
    }

    /* renamed from: b */
    public static void m38762b(Context context, ServiceConnection serviceConnection) {
        try {
            Intent intent = new Intent(context, UploadService.class);
            if (C10680c.m36334a(context, UploadService.class.getName())) {
                C10722v.m36055a("解绑并停止服务");
                if (serviceConnection != null) {
                    context.unbindService(serviceConnection);
                }
                context.stopService(intent);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public UploadInfo m38770a() {
        return this.f33318a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38764b() {
        if (this.f33318a == null) {
            ArrayList<UploadInfo> b = C8945d.m41275b();
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= b.size()) {
                    z = true;
                    break;
                } else if (b.get(i).getStatus() == 4) {
                    m38766a(b.get(i));
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                EventBus.getDefault().post(new VideoUploadEvent(1004));
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new BinderC9926c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m38768a(6, -1, null);
        C10722v.m36055a("上传服务已被销毁");
    }

    /* renamed from: a */
    private void m38766a(UploadInfo uploadInfo) {
        C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30160i, m38769a(uploadInfo.getStatus()));
        this.f33318a = uploadInfo;
        this.f33319b = this.f33318a.getSplitFileInfo().getBlockPathList();
        C10722v.m36055a("开始上传文件：" + this.f33318a);
        if (this.f33318a.getStatus() != 1) {
            this.f33318a.setStatus(1);
            C8945d.m41276a(this.f33318a);
        }
        ArrayList<UploadInfo> b = C8945d.m41275b();
        for (int i = 0; i < b.size(); i++) {
            b.get(i).getFilePath();
        }
        C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30161j, m38769a(uploadInfo.getStatus()));
        C8883h hVar = this.f33320c;
        if (hVar != null) {
            hVar.m41455a();
            this.f33320c = null;
        }
        this.f33320c = new C8883h(this.f33318a, new C9927d());
        this.f33320c.start();
    }

    /* renamed from: b */
    private void m38763b(int i) {
        C8883h hVar = this.f33320c;
        if (hVar != null) {
            hVar.m41454a(i);
        }
        this.f33318a = null;
    }

    /* renamed from: c */
    private void m38760c() {
        if (this.f33320c != null) {
            ArrayList<UploadInfo> b = C8945d.m41275b();
            for (int i = 0; i < b.size(); i++) {
                int status = b.get(i).getStatus();
                if (status == 4 || status == 1) {
                    this.f33320c.m41454a(i);
                }
            }
        }
    }

    /* renamed from: a */
    public void m38768a(int i, int i2, UploadInfo uploadInfo) {
        ArrayList<UploadInfo> b = C8945d.m41275b();
        switch (i) {
            case 1:
                m38764b();
                return;
            case 2:
                m38766a(b.get(i2));
                return;
            case 3:
                m38763b(i2);
                m38764b();
                return;
            case 4:
                if (b != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < b.size()) {
                            if (b.get(i3).getStatus() == 1) {
                                m38763b(i3);
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (b.get(i2).getSplitFileInfo() != null) {
                        m38766a(b.get(i2));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (uploadInfo.getStatus() == 1) {
                    m38763b(i2);
                }
                C8945d.m41267d(uploadInfo);
                return;
            case 6:
                m38760c();
                return;
            default:
                return;
        }
    }

    /* renamed from: com.one.cucumber.ui.mine.UploadService$c */
    /* loaded from: classes4.dex */
    class BinderC9926c extends Binder {
        BinderC9926c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public UploadService m38759a() {
            return UploadService.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.mine.UploadService$d */
    /* loaded from: classes4.dex */
    public class C9927d implements AbstractC9924a {
        private C9927d() {
        }

        @Override // com.one.cucumber.p292ui.mine.UploadService.AbstractC9924a
        /* renamed from: a */
        public void mo38755a(UploadInfo uploadInfo, SplitFileInfo.Block block) {
            if (block != null) {
                C10722v.m36055a("开始上传---------" + block.getBlockPath());
                UploadInfo f = C8945d.m41265f(UploadService.this.f33318a);
                if (f != null) {
                    f.getSplitFileInfo().setBlockPathList(UploadService.this.f33319b);
                    VideoUploadEvent videoUploadEvent = new VideoUploadEvent(1001);
                    videoUploadEvent.obj = f;
                    EventBus.getDefault().post(videoUploadEvent);
                }
            }
        }

        @Override // com.one.cucumber.p292ui.mine.UploadService.AbstractC9924a
        /* renamed from: a */
        public void mo38758a(SplitFileInfo.Block block, long j, long j2, boolean z) {
            C10722v.m36055a("正在上传的分片 【" + block.getIndex() + "/" + block.getCount() + "】：" + block.getBlockPath() + "，进度：" + ((((float) j2) * 100.0f) / ((float) j)) + "%");
            ((SplitFileInfo.Block) UploadService.this.f33319b.get(block.getIndex())).setCurrent(j2);
            if (((SplitFileInfo.Block) UploadService.this.f33319b.get(block.getIndex())).getTotal() <= 0) {
                ((SplitFileInfo.Block) UploadService.this.f33319b.get(block.getIndex())).setTotal(j);
            }
            UploadInfo f = C8945d.m41265f(UploadService.this.f33318a);
            if (f != null) {
                f.getSplitFileInfo().setBlockPathList(UploadService.this.f33319b);
                VideoUploadEvent videoUploadEvent = new VideoUploadEvent(1001);
                videoUploadEvent.obj = f;
                EventBus.getDefault().post(videoUploadEvent);
            }
        }

        @Override // com.one.cucumber.p292ui.mine.UploadService.AbstractC9924a
        /* renamed from: a */
        public void mo38756a(UploadInfo uploadInfo, int i) {
            VideoUploadEvent videoUploadEvent = new VideoUploadEvent(1002);
            videoUploadEvent.obj = Integer.valueOf(i);
            UploadInfo uploadInfo2 = C8945d.m41275b().get(i);
            uploadInfo2.setStatus(2);
            C8945d.m41270c(uploadInfo2);
            C10537c.m36869a(uploadInfo.getHash(), 2);
            EventBus.getDefault().post(videoUploadEvent);
        }

        @Override // com.one.cucumber.p292ui.mine.UploadService.AbstractC9924a
        /* renamed from: a */
        public void mo38754a(UploadInfo uploadInfo, Throwable th) {
            C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30163l);
            C8967c.m41225a(C8987b.C8999d.C9000a.C9007d.C9008a.f29694b);
            UploadService.this.f33318a = null;
            C10722v.m36055a("上传过程中错误", th);
            UploadInfo f = C8945d.m41265f(uploadInfo);
            if (f != null) {
                if (th instanceof NullPointerException) {
                    f.setSplitFileInfo(null);
                    C8945d.m41270c(f);
                    VideoUploadEvent videoUploadEvent = new VideoUploadEvent(1006);
                    videoUploadEvent.obj = f;
                    EventBus.getDefault().post(videoUploadEvent);
                } else {
                    f.setStatus(3);
                    C8945d.m41270c(f);
                    VideoUploadEvent videoUploadEvent2 = new VideoUploadEvent(1005);
                    videoUploadEvent2.obj = f;
                    EventBus.getDefault().post(videoUploadEvent2);
                }
                UploadService.this.m38764b();
            }
        }

        @Override // com.one.cucumber.p292ui.mine.UploadService.AbstractC9924a
        /* renamed from: b */
        public void mo38753b(UploadInfo uploadInfo, SplitFileInfo.Block block) {
            C10722v.m36055a("分片【" + block.getIndex() + "/" + block.getCount() + "】 上传完毕，保存路径：" + block.getUploadPath());
            StringBuilder sb = new StringBuilder();
            sb.append("一个分片上传完毕，当前上传状态：");
            sb.append(uploadInfo.getStatus());
            C10722v.m36055a(sb.toString());
            UploadInfo f = C8945d.m41265f(uploadInfo);
            if (f != null) {
                C10722v.m36055a("一个分片上传完毕，当前上传状态：" + f.getStatus());
                C8945d.m41276a(uploadInfo);
            }
        }

        @Override // com.one.cucumber.p292ui.mine.UploadService.AbstractC9924a
        /* renamed from: a */
        public void mo38757a(UploadInfo uploadInfo) {
            C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30162k);
            C8967c.m41225a(C8987b.C8999d.C9000a.C9007d.C9008a.f29693a);
            C10537c.m36869a(uploadInfo.getHash(), 1);
            UploadService.this.f33318a = null;
            C10722v.m36055a("文件保存完毕");
            C10650ay.m36467a(C9025c.C9102z.C9112j.f30162k);
            C8945d.m41267d(uploadInfo);
            C10722v.m36055a("删除分片信息，本地分片文件夹：" + uploadInfo.getSplitFileInfo().getBlockDir());
            UploadService.this.m38764b();
            VideoUploadEvent videoUploadEvent = new VideoUploadEvent(1003);
            videoUploadEvent.obj = uploadInfo;
            EventBus.getDefault().post(videoUploadEvent);
        }
    }
}
