package p477jc.sparta;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* renamed from: jc.sparta.EmptyEnumeration */
/* loaded from: classes.dex */
class EmptyEnumeration implements Enumeration {
    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return false;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        throw new NoSuchElementException();
    }
}
