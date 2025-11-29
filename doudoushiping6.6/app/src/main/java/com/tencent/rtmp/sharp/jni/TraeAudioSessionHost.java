package com.tencent.rtmp.sharp.jni;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes5.dex */
public class TraeAudioSessionHost {
    private ArrayList<C13103a> _sessionInfoList = new ArrayList<>();
    private ReentrantLock mLock = new ReentrantLock();

    /* renamed from: com.tencent.rtmp.sharp.jni.TraeAudioSessionHost$a */
    /* loaded from: classes5.dex */
    public class C13103a {

        /* renamed from: a */
        public long f45767a;

        public C13103a() {
        }
    }

    public C13103a find(long j) {
        C13103a aVar;
        this.mLock.lock();
        int i = 0;
        while (true) {
            if (i >= this._sessionInfoList.size()) {
                aVar = null;
                break;
            }
            aVar = this._sessionInfoList.get(i);
            if (aVar.f45767a == j) {
                break;
            }
            i++;
        }
        this.mLock.unlock();
        return aVar;
    }

    public void add(long j, Context context) {
        if (find(j) == null) {
            C13103a aVar = new C13103a();
            aVar.f45767a = j;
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
            } else if (this._sessionInfoList.get(i).f45767a == j) {
                this._sessionInfoList.remove(i);
                break;
            } else {
                i++;
            }
        }
        this.mLock.unlock();
    }
}
