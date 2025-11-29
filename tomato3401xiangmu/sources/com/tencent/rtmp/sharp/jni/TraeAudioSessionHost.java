package com.tencent.rtmp.sharp.jni;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes3.dex */
public class TraeAudioSessionHost {
    private ArrayList<a> _sessionInfoList = new ArrayList<>();
    private ReentrantLock mLock = new ReentrantLock();

    /* loaded from: classes3.dex */
    public class a {

        /* renamed from: a */
        public long f1600a;

        public a() {
            TraeAudioSessionHost.this = r1;
        }
    }

    public a find(long j) {
        a aVar;
        this.mLock.lock();
        int i = 0;
        while (true) {
            if (i >= this._sessionInfoList.size()) {
                aVar = null;
                break;
            }
            aVar = this._sessionInfoList.get(i);
            if (aVar.f1600a == j) {
                break;
            }
            i++;
        }
        this.mLock.unlock();
        return aVar;
    }

    public void add(long j, Context context) {
        if (find(j) == null) {
            a aVar = new a();
            aVar.f1600a = j;
            this.mLock.lock();
            this._sessionInfoList.add(aVar);
            this.mLock.unlock();
        }
    }

    public void remove(long j) {
        this.mLock.lock();
        int i = 0;
        while (true) {
            if (i >= this._sessionInfoList.size()) {
                break;
            } else if (this._sessionInfoList.get(i).f1600a == j) {
                this._sessionInfoList.remove(i);
                break;
            } else {
                i++;
            }
        }
        this.mLock.unlock();
    }
}
