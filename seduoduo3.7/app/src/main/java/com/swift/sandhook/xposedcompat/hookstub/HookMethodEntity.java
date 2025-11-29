package com.swift.sandhook.xposedcompat.hookstub;

import com.swift.sandhook.SandHook;
import com.swift.sandhook.utils.ParamWrapper;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes2.dex */
public class HookMethodEntity {
    public Method backup;
    public Method hook;
    public boolean isStatic;
    public Member origin;
    public Class[] parType;
    public Class retType;

    public HookMethodEntity(Member member, Method method, Method method2) {
        this.origin = member;
        this.hook = method;
        this.backup = method2;
        this.isStatic = Modifier.isStatic(member.getModifiers());
    }

    public Object getArg(int i, long j) {
        return ParamWrapper.addressToObject(this.parType[i], j);
    }

    public Object[] getArgs(long... jArr) {
        if (jArr == null || jArr.length == 0) {
            return new Object[0];
        }
        Class[] clsArr = this.parType;
        if (clsArr == null || clsArr.length == 0) {
            return new Object[0];
        }
        int i = !this.isStatic ? 1 : 0;
        Object[] objArr = new Object[clsArr.length];
        for (int i2 = i; i2 < this.parType.length + i; i2++) {
            int i3 = i2 - i;
            objArr[i3] = getArg(i3, jArr[i2]);
        }
        return objArr;
    }

    public long[] getArgsAddress(long[] jArr, Object... objArr) {
        long[] jArr2;
        int i = 0;
        if (jArr == null || jArr.length == 0) {
            return new long[0];
        }
        int i2 = 1;
        if (!this.isStatic) {
            jArr2 = new long[jArr.length + 1];
            jArr2[0] = jArr[0];
        } else {
            jArr2 = new long[jArr.length];
            i2 = 0;
        }
        while (true) {
            Class[] clsArr = this.parType;
            if (i >= clsArr.length) {
                return jArr2;
            }
            jArr2[i + i2] = ParamWrapper.objectToAddress(clsArr[i], objArr[i]);
            i++;
        }
    }

    public Object getResult(long j) {
        if (isVoid()) {
            return null;
        }
        return ParamWrapper.addressToObject(this.retType, j);
    }

    public long getResultAddress(Object obj) {
        if (isVoid()) {
            return 0L;
        }
        return ParamWrapper.objectToAddress(this.retType, obj);
    }

    public Object getThis(long j) {
        if (this.isStatic) {
            return null;
        }
        return SandHook.getObject(j);
    }

    public boolean isConstructor() {
        return this.origin instanceof Constructor;
    }

    public boolean isVoid() {
        Class cls = this.retType;
        return cls == null || Void.TYPE.equals(cls);
    }
}
