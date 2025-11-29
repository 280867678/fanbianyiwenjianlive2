package androidx.recyclerview.widget;

import java.util.List;

class OpReorderer {
    final Callback mCallback;

    interface Callback {
        UpdateOp obtainUpdateOp(int i, int i2, int i3, Object obj);

        void recycleUpdateOp(UpdateOp updateOp);
    }

    OpReorderer(Callback callback) {
        this.mCallback = callback;
    }

    void reorderOps(List<UpdateOp> list) {
        while (true) {
            int lastMoveOutOfOrder = getLastMoveOutOfOrder(list);
            if (lastMoveOutOfOrder != -1) {
                swapMoveOp(list, lastMoveOutOfOrder, lastMoveOutOfOrder + 1);
            } else {
                return;
            }
        }
    }

    private void swapMoveOp(List<UpdateOp> list, int i, int i2) {
        UpdateOp updateOp = (UpdateOp) list.get(i);
        UpdateOp updateOp2 = (UpdateOp) list.get(i2);
        int i3 = updateOp2.cmd;
        if (i3 == 1) {
            swapMoveAdd(list, i, updateOp, i2, updateOp2);
        } else if (i3 == 2) {
            swapMoveRemove(list, i, updateOp, i2, updateOp2);
        } else if (i3 == 4) {
            swapMoveUpdate(list, i, updateOp, i2, updateOp2);
        }
    }

    void swapMoveRemove(List<UpdateOp> list, int i, UpdateOp updateOp, int i2, UpdateOp updateOp2) {
        Object obj;
        int i3;
        int i4;
        UpdateOp updateOp3;
        int i5;
        int i6 = updateOp.positionStart;
        int i7 = updateOp.itemCount;
        Object obj2 = null;
        if (i6 < i7) {
            if (updateOp2.positionStart == i6 && updateOp2.itemCount == i7 - i6) {
                obj = null;
            } else {
                obj = null;
                i7 = updateOp.itemCount;
                i3 = updateOp2.positionStart;
                if (i7 < i3) {
                    updateOp2.positionStart = i3 - 1;
                } else {
                    i4 = updateOp2.itemCount;
                    if (i7 < i3 + i4) {
                        updateOp2.itemCount = i4 - 1;
                        updateOp.cmd = 2;
                        updateOp.itemCount = 1;
                        if (updateOp2.itemCount == 0) {
                            list.remove(i2);
                            this.mCallback.recycleUpdateOp(updateOp2);
                        }
                        return;
                    }
                }
                i7 = updateOp.positionStart;
                i3 = updateOp2.positionStart;
                updateOp3 = null;
                if (i7 <= i3) {
                    updateOp2.positionStart = i3 + 1;
                } else {
                    i5 = updateOp2.itemCount;
                    if (i7 < i3 + i5) {
                        updateOp3 = this.mCallback.obtainUpdateOp(2, i7 + 1, (i3 + i5) - i7, null);
                        updateOp2.itemCount = updateOp.positionStart - updateOp2.positionStart;
                    }
                }
                if (obj2 != null) {
                    list.set(i, updateOp2);
                    list.remove(i2);
                    this.mCallback.recycleUpdateOp(updateOp);
                    return;
                }
                if (obj != null) {
                    if (updateOp3 != null) {
                        i6 = updateOp.positionStart;
                        if (i6 > updateOp3.positionStart) {
                            updateOp.positionStart = i6 - updateOp3.itemCount;
                        }
                        i6 = updateOp.itemCount;
                        if (i6 > updateOp3.positionStart) {
                            updateOp.itemCount = i6 - updateOp3.itemCount;
                        }
                    }
                    i6 = updateOp.positionStart;
                    if (i6 > updateOp2.positionStart) {
                        updateOp.positionStart = i6 - updateOp2.itemCount;
                    }
                    i6 = updateOp.itemCount;
                    if (i6 > updateOp2.positionStart) {
                        updateOp.itemCount = i6 - updateOp2.itemCount;
                    }
                } else {
                    if (updateOp3 != null) {
                        i6 = updateOp.positionStart;
                        if (i6 >= updateOp3.positionStart) {
                            updateOp.positionStart = i6 - updateOp3.itemCount;
                        }
                        i6 = updateOp.itemCount;
                        if (i6 >= updateOp3.positionStart) {
                            updateOp.itemCount = i6 - updateOp3.itemCount;
                        }
                    }
                    i6 = updateOp.positionStart;
                    if (i6 >= updateOp2.positionStart) {
                        updateOp.positionStart = i6 - updateOp2.itemCount;
                    }
                    i6 = updateOp.itemCount;
                    if (i6 >= updateOp2.positionStart) {
                        updateOp.itemCount = i6 - updateOp2.itemCount;
                    }
                }
                list.set(i, updateOp2);
                if (updateOp.positionStart != updateOp.itemCount) {
                    list.set(i2, updateOp);
                } else {
                    list.remove(i2);
                }
                if (updateOp3 != null) {
                    list.add(i, updateOp3);
                }
            }
        } else if (updateOp2.positionStart == i7 + 1 && updateOp2.itemCount == i6 - i7) {
            obj = 1;
        } else {
            obj = 1;
            i7 = updateOp.itemCount;
            i3 = updateOp2.positionStart;
            if (i7 < i3) {
                i4 = updateOp2.itemCount;
                if (i7 < i3 + i4) {
                    updateOp2.itemCount = i4 - 1;
                    updateOp.cmd = 2;
                    updateOp.itemCount = 1;
                    if (updateOp2.itemCount == 0) {
                        list.remove(i2);
                        this.mCallback.recycleUpdateOp(updateOp2);
                    }
                    return;
                }
            }
            updateOp2.positionStart = i3 - 1;
            i7 = updateOp.positionStart;
            i3 = updateOp2.positionStart;
            updateOp3 = null;
            if (i7 <= i3) {
                i5 = updateOp2.itemCount;
                if (i7 < i3 + i5) {
                    updateOp3 = this.mCallback.obtainUpdateOp(2, i7 + 1, (i3 + i5) - i7, null);
                    updateOp2.itemCount = updateOp.positionStart - updateOp2.positionStart;
                }
            } else {
                updateOp2.positionStart = i3 + 1;
            }
            if (obj2 != null) {
                if (obj != null) {
                    if (updateOp3 != null) {
                        i6 = updateOp.positionStart;
                        if (i6 >= updateOp3.positionStart) {
                            updateOp.positionStart = i6 - updateOp3.itemCount;
                        }
                        i6 = updateOp.itemCount;
                        if (i6 >= updateOp3.positionStart) {
                            updateOp.itemCount = i6 - updateOp3.itemCount;
                        }
                    }
                    i6 = updateOp.positionStart;
                    if (i6 >= updateOp2.positionStart) {
                        updateOp.positionStart = i6 - updateOp2.itemCount;
                    }
                    i6 = updateOp.itemCount;
                    if (i6 >= updateOp2.positionStart) {
                        updateOp.itemCount = i6 - updateOp2.itemCount;
                    }
                } else {
                    if (updateOp3 != null) {
                        i6 = updateOp.positionStart;
                        if (i6 > updateOp3.positionStart) {
                            updateOp.positionStart = i6 - updateOp3.itemCount;
                        }
                        i6 = updateOp.itemCount;
                        if (i6 > updateOp3.positionStart) {
                            updateOp.itemCount = i6 - updateOp3.itemCount;
                        }
                    }
                    i6 = updateOp.positionStart;
                    if (i6 > updateOp2.positionStart) {
                        updateOp.positionStart = i6 - updateOp2.itemCount;
                    }
                    i6 = updateOp.itemCount;
                    if (i6 > updateOp2.positionStart) {
                        updateOp.itemCount = i6 - updateOp2.itemCount;
                    }
                }
                list.set(i, updateOp2);
                if (updateOp.positionStart != updateOp.itemCount) {
                    list.remove(i2);
                } else {
                    list.set(i2, updateOp);
                }
                if (updateOp3 != null) {
                    list.add(i, updateOp3);
                }
            }
            list.set(i, updateOp2);
            list.remove(i2);
            this.mCallback.recycleUpdateOp(updateOp);
            return;
        }
        obj2 = 1;
        i7 = updateOp.itemCount;
        i3 = updateOp2.positionStart;
        if (i7 < i3) {
            updateOp2.positionStart = i3 - 1;
        } else {
            i4 = updateOp2.itemCount;
            if (i7 < i3 + i4) {
                updateOp2.itemCount = i4 - 1;
                updateOp.cmd = 2;
                updateOp.itemCount = 1;
                if (updateOp2.itemCount == 0) {
                    list.remove(i2);
                    this.mCallback.recycleUpdateOp(updateOp2);
                }
                return;
            }
        }
        i7 = updateOp.positionStart;
        i3 = updateOp2.positionStart;
        updateOp3 = null;
        if (i7 <= i3) {
            updateOp2.positionStart = i3 + 1;
        } else {
            i5 = updateOp2.itemCount;
            if (i7 < i3 + i5) {
                updateOp3 = this.mCallback.obtainUpdateOp(2, i7 + 1, (i3 + i5) - i7, null);
                updateOp2.itemCount = updateOp.positionStart - updateOp2.positionStart;
            }
        }
        if (obj2 != null) {
            list.set(i, updateOp2);
            list.remove(i2);
            this.mCallback.recycleUpdateOp(updateOp);
            return;
        }
        if (obj != null) {
            if (updateOp3 != null) {
                i6 = updateOp.positionStart;
                if (i6 > updateOp3.positionStart) {
                    updateOp.positionStart = i6 - updateOp3.itemCount;
                }
                i6 = updateOp.itemCount;
                if (i6 > updateOp3.positionStart) {
                    updateOp.itemCount = i6 - updateOp3.itemCount;
                }
            }
            i6 = updateOp.positionStart;
            if (i6 > updateOp2.positionStart) {
                updateOp.positionStart = i6 - updateOp2.itemCount;
            }
            i6 = updateOp.itemCount;
            if (i6 > updateOp2.positionStart) {
                updateOp.itemCount = i6 - updateOp2.itemCount;
            }
        } else {
            if (updateOp3 != null) {
                i6 = updateOp.positionStart;
                if (i6 >= updateOp3.positionStart) {
                    updateOp.positionStart = i6 - updateOp3.itemCount;
                }
                i6 = updateOp.itemCount;
                if (i6 >= updateOp3.positionStart) {
                    updateOp.itemCount = i6 - updateOp3.itemCount;
                }
            }
            i6 = updateOp.positionStart;
            if (i6 >= updateOp2.positionStart) {
                updateOp.positionStart = i6 - updateOp2.itemCount;
            }
            i6 = updateOp.itemCount;
            if (i6 >= updateOp2.positionStart) {
                updateOp.itemCount = i6 - updateOp2.itemCount;
            }
        }
        list.set(i, updateOp2);
        if (updateOp.positionStart != updateOp.itemCount) {
            list.set(i2, updateOp);
        } else {
            list.remove(i2);
        }
        if (updateOp3 != null) {
            list.add(i, updateOp3);
        }
    }

    private void swapMoveAdd(List<UpdateOp> list, int i, UpdateOp updateOp, int i2, UpdateOp updateOp2) {
        int i3 = updateOp.itemCount < updateOp2.positionStart ? -1 : 0;
        if (updateOp.positionStart < updateOp2.positionStart) {
            i3++;
        }
        int i4 = updateOp2.positionStart;
        int i5 = updateOp.positionStart;
        if (i4 <= i5) {
            updateOp.positionStart = i5 + updateOp2.itemCount;
        }
        i4 = updateOp2.positionStart;
        i5 = updateOp.itemCount;
        if (i4 <= i5) {
            updateOp.itemCount = i5 + updateOp2.itemCount;
        }
        updateOp2.positionStart += i3;
        list.set(i, updateOp2);
        list.set(i2, updateOp);
    }

    void swapMoveUpdate(List<UpdateOp> list, int i, UpdateOp updateOp, int i2, UpdateOp updateOp2) {
        int i3;
        Object obtainUpdateOp;
        int i4;
        int i5 = updateOp.itemCount;
        int i6 = updateOp2.positionStart;
        Object obj = null;
        if (i5 < i6) {
            updateOp2.positionStart = i6 - 1;
        } else {
            i3 = updateOp2.itemCount;
            if (i5 < i6 + i3) {
                updateOp2.itemCount = i3 - 1;
                obtainUpdateOp = this.mCallback.obtainUpdateOp(4, updateOp.positionStart, 1, updateOp2.payload);
                i6 = updateOp.positionStart;
                i3 = updateOp2.positionStart;
                if (i6 > i3) {
                    updateOp2.positionStart = i3 + 1;
                } else {
                    i4 = updateOp2.itemCount;
                    if (i6 < i3 + i4) {
                        i3 = (i3 + i4) - i6;
                        obj = this.mCallback.obtainUpdateOp(4, i6 + 1, i3, updateOp2.payload);
                        updateOp2.itemCount -= i3;
                    }
                }
                list.set(i2, updateOp);
                if (updateOp2.itemCount <= null) {
                    list.set(i, updateOp2);
                } else {
                    list.remove(i);
                    this.mCallback.recycleUpdateOp(updateOp2);
                }
                if (obtainUpdateOp != null) {
                    list.add(i, obtainUpdateOp);
                }
                if (obj != null) {
                    list.add(i, obj);
                }
            }
        }
        obtainUpdateOp = null;
        i6 = updateOp.positionStart;
        i3 = updateOp2.positionStart;
        if (i6 > i3) {
            i4 = updateOp2.itemCount;
            if (i6 < i3 + i4) {
                i3 = (i3 + i4) - i6;
                obj = this.mCallback.obtainUpdateOp(4, i6 + 1, i3, updateOp2.payload);
                updateOp2.itemCount -= i3;
            }
        } else {
            updateOp2.positionStart = i3 + 1;
        }
        list.set(i2, updateOp);
        if (updateOp2.itemCount <= null) {
            list.remove(i);
            this.mCallback.recycleUpdateOp(updateOp2);
        } else {
            list.set(i, updateOp2);
        }
        if (obtainUpdateOp != null) {
            list.add(i, obtainUpdateOp);
        }
        if (obj != null) {
            list.add(i, obj);
        }
    }

    private int getLastMoveOutOfOrder(List<UpdateOp> list) {
        Object obj = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((UpdateOp) list.get(size)).cmd != 8) {
                obj = 1;
            } else if (obj != null) {
                return size;
            }
        }
        return -1;
    }
}
