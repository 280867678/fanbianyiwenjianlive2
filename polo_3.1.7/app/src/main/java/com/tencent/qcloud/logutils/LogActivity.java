package com.tencent.qcloud.logutils;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LogActivity extends AppCompatActivity {
    public static String TAG = LogActivity.class.getSimpleName();
    public static c customerAdapter;
    public ListView listView;
    public Handler mainHandler = new Handler(Looper.getMainLooper());

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LogActivity.this.finish();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Bundle extras = LogActivity.this.getIntent().getExtras();
            if (extras != null) {
                LogActivity.this.initItems(extras.getString(LogServer.FILE_PARENT_PATH_KEY, null), extras.getStringArrayList(LogServer.FILE_NAME_KEY));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends BaseAdapter {

        /* renamed from: b  reason: collision with root package name */
        public List<String> f6395b = new ArrayList(20);

        /* renamed from: c  reason: collision with root package name */
        public String f6396c;

        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.a(c.this.f6396c + File.separator + ((TextView) view).getText().toString().trim());
            }
        }

        public c() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f6395b.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i2) {
            return this.f6395b.get(i2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.tencent.qcloud.logutils.LogActivity] */
        @Override // android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View view2;
            d dVar;
            if (view == null) {
                dVar = new d(null);
                view2 = LayoutInflater.from(LogActivity.this).inflate(R.layout.item_log, (ViewGroup) null, false);
                dVar.f6399a = (TextView) view2.findViewById(R.id.pathId);
                view2.setTag(dVar);
            } else {
                dVar = (d) view.getTag();
                view2 = view;
            }
            dVar.f6399a.setText(this.f6395b.get(i2));
            dVar.setViewOnClick(new a());
            return view2;
        }

        public final void a(String str) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(str));
            LogActivity.this.startActivity(Intent.createChooser(intent, "分享"));
        }
    }

    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public TextView f6399a;

        public d() {
        }

        public void setViewOnClick(View.OnClickListener onClickListener) {
            this.f6399a.setOnClickListener(onClickListener);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initItems(String str, List<String> list) {
        if (list != null && str != null) {
            customerAdapter.f6396c = str;
            customerAdapter.f6395b.addAll(list);
            customerAdapter.notifyDataSetChanged();
        }
    }

    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        LogActivity.super.onCreate(bundle);
        setContentView(R.layout.activity_log);
        findViewById(R.id.backId).setOnClickListener(new a());
        this.listView = (ListView) findViewById(R.id.item_list);
        customerAdapter = new c();
        this.mainHandler.postDelayed(new b(), 30L);
        this.listView.setAdapter((ListAdapter) customerAdapter);
    }
}
