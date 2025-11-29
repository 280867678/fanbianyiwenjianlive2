package com.eclipsesource.p057v8.utils;

import com.eclipsesource.p057v8.C1274V8;
import com.eclipsesource.p057v8.ReferenceHandler;
import com.eclipsesource.p057v8.V8Value;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.eclipsesource.v8.utils.MemoryManager */
public class MemoryManager {
    private MemoryManagerReferenceHandler memoryManagerReferenceHandler;
    private ArrayList<V8Value> references = new ArrayList<>();
    private boolean released = false;
    private boolean releasing = false;

    /* renamed from: v8 */
    private C1274V8 f1322v8;

    public MemoryManager(C1274V8 v8) {
        this.f1322v8 = v8;
        this.memoryManagerReferenceHandler = new MemoryManagerReferenceHandler();
        v8.addReferenceHandler(this.memoryManagerReferenceHandler);
    }

    public int getObjectReferenceCount() {
        checkReleased();
        return this.references.size();
    }

    public void persist(V8Value v8Value) {
        this.f1322v8.getLocker().checkThread();
        checkReleased();
        this.references.remove(v8Value);
    }

    public boolean isReleased() {
        return this.released;
    }

    /* JADX INFO: finally extract failed */
    public void release() {
        this.f1322v8.getLocker().checkThread();
        if (!this.released) {
            this.releasing = true;
            try {
                Iterator<V8Value> it = this.references.iterator();
                while (it.hasNext()) {
                    it.next().close();
                }
                this.f1322v8.removeReferenceHandler(this.memoryManagerReferenceHandler);
                this.references.clear();
                this.releasing = false;
                this.released = true;
            } catch (Throwable th) {
                this.releasing = false;
                throw th;
            }
        }
    }

    private void checkReleased() {
        if (this.released) {
            throw new IllegalStateException("Memory manager released");
        }
    }

    /* renamed from: com.eclipsesource.v8.utils.MemoryManager$MemoryManagerReferenceHandler */
    private class MemoryManagerReferenceHandler implements ReferenceHandler {
        private MemoryManagerReferenceHandler() {
        }

        @Override // com.eclipsesource.p057v8.ReferenceHandler
        public void v8HandleCreated(V8Value v8Value) {
            MemoryManager.this.references.add(v8Value);
        }

        @Override // com.eclipsesource.p057v8.ReferenceHandler
        public void v8HandleDisposed(V8Value v8Value) {
            if (!MemoryManager.this.releasing) {
                Iterator it = MemoryManager.this.references.iterator();
                while (it.hasNext()) {
                    if (it.next() == v8Value) {
                        it.remove();
                        return;
                    }
                }
            }
        }
    }
}
