package com.quicksoft.aispltask
import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecentSearchAdapter(
    val memberlist: MutableList<model>,
    private val activity: Activity
) : RecyclerView.Adapter<RecentSearchAdapter.BaseViewHolder>() {

    override fun getItemCount(): Int {
        return memberlist.size
   }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.listitems, parent, false)

        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: BaseViewHolder, position: Int) {
        val member = memberlist[position]
        if (holder is UserViewHolder) {
            holder.membername.text = member.name
            holder.mobilno.text = member.mobile
            holder.memberrole.text = member.role
            holder.subscriptionamt.text = member.subscriptionFee
            holder.loanamount.text = member.loanAmount
            holder.depositamount.text = member.depositAmount
        }

    }


    open class BaseViewHolder(view: View) : RecyclerView.ViewHolder(view)

    class UserViewHolder(view: View) : BaseViewHolder(view) {
        val membername: TextView = view.findViewById(R.id.menbername)
        val mobilno: TextView = view.findViewById(R.id.mobilno)
        val memberrole: TextView = view.findViewById(R.id.menberrole)
        val subscriptionamt: TextView = view.findViewById(R.id.subscriptionamt)
        val loanamount: TextView = view.findViewById(R.id.loanamounttext)
        val depositamount: TextView = view.findViewById(R.id.depositamounttext)

    }


}
