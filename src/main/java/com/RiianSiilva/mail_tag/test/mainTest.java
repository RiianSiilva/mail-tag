package com.RiianSiilva.mail_tag.test;

import com.RiianSiilva.mail_tag.model.MailAccount;
import com.RiianSiilva.mail_tag.model.ProvedorEmail;

import java.time.LocalDateTime;

public class mainTest {
     static void main(String[] args){

         ProvedorEmail provedorEmail = new ProvedorEmail();
         MailAccount mailAccount = new MailAccount(01L, "Rian@Gmail.com", provedorEmail, true);
         System.out.println(mailAccount.getConectada());
         System.out.println(mailAccount.estaDisponivel());
         mailAccount.registrarSinc(LocalDateTime.now());
         System.out.println(mailAccount.getUltimaSincronizacao());
    }
}
