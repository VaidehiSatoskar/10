class Pattern{
        public static void main(String[] args){
                int R=4;
                for(int i=1;i<=R;i++){
                        char ch=(char)(64+R);
                        for(int j=i;j<=R;j++){
                                System.out.print(ch + "        ");
                                ch--;
                        }
                        System.out.println();
                }
        }
}
