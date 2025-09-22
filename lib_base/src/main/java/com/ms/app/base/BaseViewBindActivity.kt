package com.ms.app.base

import android.view.LayoutInflater
import androidx.viewbinding.ViewBinding
import com.ms.app.base.ext.saveAs
import com.ms.app.base.ext.saveAsUnChecked
import java.lang.reflect.ParameterizedType

abstract class BaseViewBindActivity<VB : ViewBinding> : BaseActivity() {

    lateinit var mBinding: VB

    override fun setContentLayout() {
        val type = javaClass.genericSuperclass
        val vbClass: Class<VB> = type!!.saveAs<ParameterizedType>().actualTypeArguments[0].saveAs()
        val method = vbClass.getDeclaredMethod("inflate", LayoutInflater::class.java)
        mBinding = method.invoke(this, layoutInflater)!!.saveAsUnChecked()
        setContentView(mBinding.root)
    }

    override fun getLayoutResId(): Int = 0

}